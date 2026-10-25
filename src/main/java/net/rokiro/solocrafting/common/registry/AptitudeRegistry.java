package net.rokiro.solocrafting.common.registry;

import net.rokiro.solocrafting.common.utils.AptitudeDefinition;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class AptitudeRegistry {

    public static final Map<String, AptitudeDefinition> DEFINITIONS = new HashMap<>();

    public static void register(AptitudeDefinition definition){
        DEFINITIONS.put(definition.getKey(), definition);
    }

    public static AptitudeDefinition get(String key){
        return DEFINITIONS.get(key);
    }

    public static Collection<AptitudeDefinition> getAll(){
        return DEFINITIONS.values();
    }


}
