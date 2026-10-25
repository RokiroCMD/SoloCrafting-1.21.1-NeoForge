package net.rokiro.solocrafting.client.event.custom;

import net.rokiro.solocrafting.common.utils.CustomModEvent;

public class AptitudeDataUpdateClientEvent extends CustomModEvent<AptitudeDataUpdateClientEvent.AptitudeInfo> {

    public record AptitudeInfo(String key, int level){}

    private static AptitudeDataUpdateClientEvent instance;

    public static AptitudeDataUpdateClientEvent getInstance() {
        if (instance == null){
            instance = new AptitudeDataUpdateClientEvent();
        }
        return instance;
    }
}
