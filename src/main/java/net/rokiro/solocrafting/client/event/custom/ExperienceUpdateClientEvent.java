package net.rokiro.solocrafting.client.event.custom;

import net.rokiro.solocrafting.common.utils.CustomModEvent;

public class ExperienceUpdateClientEvent extends CustomModEvent<ExperienceUpdateClientEvent.ExperienceInfo> {

    private static ExperienceUpdateClientEvent instance;

    public record ExperienceInfo(int xpIncrement, int xpTotal, int requiredXp){}


    public static ExperienceUpdateClientEvent getInstance() {
        if (instance== null){
            instance = new ExperienceUpdateClientEvent();
        }
        return instance;
    }
}
