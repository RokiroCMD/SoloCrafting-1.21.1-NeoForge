package net.rokiro.solocrafting.client.event.custom;

import net.rokiro.solocrafting.common.utils.CustomModEvent;

public class LevelUpdateClientEvent extends CustomModEvent<LevelUpdateClientEvent.LevelInfo> {

    private static LevelUpdateClientEvent instance;

    public record LevelInfo(int lastLevel, int newLevel){}

    public static LevelUpdateClientEvent getInstance(){
        if (instance==null){
            instance = new LevelUpdateClientEvent();
        }
        return instance;
    }


}
