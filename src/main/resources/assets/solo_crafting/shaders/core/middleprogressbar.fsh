#version 150

in vec2 texCoord;

uniform vec3 ProgressColor;
uniform float Progress;
uniform float BorderThicknes;
uniform float NewProgress;
uniform float AnimationTime;
uniform float AnimationDuration;
uniform vec3 BackColor;


out vec4 fragColor;

void main(){

    float animatedProgress = Progress - (Progress - NewProgress) * abs(sin(AnimationTime * (3.14159 / 2.0) / AnimationDuration));

    float y = texCoord.x;

    float raw = 1.0 - sin(y * 3.14159);
    float result = 1.0 - step(sin(y * 3.14159), 1. - animatedProgress);

    float animatedBorder = BorderThicknes * (1. - AnimationTime / AnimationDuration);;
    float border = 1.0 - step( smoothstep(animatedProgress - animatedBorder, animatedProgress, raw) - smoothstep(animatedProgress, animatedProgress,raw), 0.0);

    vec3 color = mix(BackColor, ProgressColor, result);

    vec3 resultColor = mix(color, vec3(1.,1.,1.), border);

    fragColor = vec4(resultColor,1.0f);
}