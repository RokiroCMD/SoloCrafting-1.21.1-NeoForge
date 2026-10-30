#version 150

in vec2 texCoord;

uniform float AnimationTime;

out vec4 fragColor;

void main(){
    vec2 st = texCoord.xy;

    float strength = 15.0;
    float radius   = -0.1;

    st.y = 1.0 - st.y;
    vec2 center = st - 0.5;

    float dist = length(center);

    float angle = strength * max(0.0, AnimationTime * radius - dist);

    float s = sin(angle);
    float c = cos(angle);
    vec2 twisted = vec2(
    c * center.x - s * center.y,
    s * center.x + c * center.y
    );

    vec2 finalUV = twisted + 0.5;
    float mask = step(dist, min(AnimationTime * 0.1, 0.5) );

    // --- Ángulo polar DESPUÉS de la distorsión ---
    vec2 twistedCenter = finalUV - 0.5;
    float polarAngle = atan(twistedCenter.y, twistedCenter.x); // -PI a PI

    // Franjas de espiral usando ángulo + dist
    float spiral = sin(polarAngle * 4.0 + dist * 50.0 - AnimationTime * 3.0);
    float t = clamp(dist * 2.0, 0.1, 1.0);

    // Colores
    vec3 white   = vec3(0.85, 0.92, 1.00);
    vec3 celeste = vec3(0.20, 0.50, 0.90);
    vec3 marino  = vec3(0.03, 0.08, 0.30);

    // Gradiente radial base
    vec3 baseCol = mix(
        mix(white, celeste, smoothstep(0.0, 0.75, t)),
        marino,
        smoothstep(0.75, 1.01, t)
    );

    // Modular el color con la espiral → hace visible el vórtice
    float spiralMask = smoothstep(-1.5, 3.0, spiral);
    vec3 col = mix(baseCol * 1.75, baseCol, spiralMask);


    if (mask == 0) discard;
    fragColor = vec4(col, 1.0);
}

