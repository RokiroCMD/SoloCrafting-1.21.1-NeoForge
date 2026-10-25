#version 150

in vec2 texCoord0;
uniform float AnimationTime;
uniform vec3 BaseColor;
out vec4 fragColor;


float hash(vec2 p) {
    return fract(sin(dot(p, vec2(127.1, 311.7))) * 43758.5453);
}

float noise(vec2 p) {
    vec2 i = floor(p);
    vec2 f = fract(p);
    f = f * f * (3.0 - 2.0 * f);
    float a = hash(i);
    float b = hash(i + vec2(1.0, 0.0));
    float c = hash(i + vec2(0.0, 1.0));
    float d = hash(i + vec2(1.0, 1.0));
    return mix(mix(a, b, f.x), mix(c, d, f.x), f.y);
}

float fbm(vec2 p) {
    float value = 0.0;
    float amplitude = 0.5;
    for (int i = 0; i < 4; i++) {
        value += amplitude * noise(p);
        p *= 2.0;
        amplitude *= 0.5;
    }
    return value;
}

float linePattern(vec2 uv, float freq, float speed, float thickness) {
    float wave = sin(uv.x * freq + AnimationTime * speed) * 0.15;
    float d = abs(uv.y - 0.5 - wave);
    return smoothstep(thickness, 0.0, d);
}

void main() {
    // Normalized pixel coordinates (from 0 to 1)
    vec2 uv = texCoord0;

    vec3 neon = BaseColor * 2.0;

    // ============ BASE DEL HOLOGRAMA ============

    float edgeDist = min(min(uv.x, 1.0 - uv.x), min(uv.y, 1.0 - uv.y));
    float edgeGlow = 1.0 - smoothstep(0.0, 0.1, edgeDist);

    float scanline = sin(uv.y * 300.0 - AnimationTime * 10.0) * 0.5 + 0.5;
    scanline = pow(scanline, 3.0) * 0.05;

    float scanBand = smoothstep(0.0, 0.05, abs(fract(uv.y * 2.0 - AnimationTime * 0.3) - 0.5));
    float bandGlow = (1.0 - scanBand) * 0.25;

    // ============ LÍNEAS ABSTRACTAS ============

    float l1 = linePattern(uv, 6.0, 1.2, 0.005);
    float l2 = linePattern(uv + vec2(0.0, 0.2), 4.0, -0.8, 0.002);
    float l3 = linePattern(uv - vec2(0.1, 0.1), 6.0, -0.6, 0.01);
    float lines = l1 + l2 * 0.7 + l3 * 0.5;

    float pulse1 = smoothstep(0.02, 0.0, abs(fract(uv.x * 0.5 - AnimationTime * 0.3) - 0.5) - 0.47);
    float node = pulse1 * l1 * 2.0;

    // ============ BLOBS / DISSOLVE ============

    float blobNoise = fbm(uv * 4.0 + vec2(AnimationTime * 0.15, AnimationTime * 0.1));
    float blobs = smoothstep(0.45, 0.55, blobNoise) * (1.0 - smoothstep(0.55, 0.65, blobNoise));
    vec3 blobColor = neon * blobs * 0.05;

    // ============ FLICKER ============

    float flicker = 0.92 + 0.08 * sin(AnimationTime * 15.0) * step(0.98, hash(vec2(floor(AnimationTime * 8.0), 0.0)));

    // ============ COMPOSICIÓN FINAL ============

    vec3 color = BaseColor * (0.35 + edgeGlow * 0.6 + bandGlow);
    color += neon * lines * 0.5;
    color += neon * node;
    color += scanline;
    color += blobColor;
    color *= flicker;

    float alpha = clamp(
            0.3 + edgeGlow * 0.4 + scanline + lines * 0.25 + blobs * 0.2,
            0.0, 0.9
    );

    fragColor = vec4(color, alpha);
}