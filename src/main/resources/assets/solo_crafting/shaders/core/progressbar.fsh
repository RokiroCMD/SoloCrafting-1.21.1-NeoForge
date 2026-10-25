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
    float animatedProgress = Progress - (Progress - NewProgress)  * abs(sin(AnimationTime * (3.14159 / 2.0) / AnimationDuration));
    float y = step(texCoord.x, animatedProgress);

    vec3 color = mix(BackColor, ProgressColor, y);

    float animatedBorder = BorderThicknes * (1. - AnimationTime / AnimationDuration);

    float border = smoothstep(animatedProgress, animatedProgress, texCoord.x) - smoothstep(animatedProgress + animatedBorder, animatedProgress + animatedBorder, texCoord.x);
    border = 1.0 - step(border, 0.0);
    vec3 resultColor = mix(color, vec3(1.0,1.0,1.0), border);

    fragColor = vec4(resultColor,1.0);
}