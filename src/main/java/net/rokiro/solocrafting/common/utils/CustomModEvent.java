package net.rokiro.solocrafting.common.utils;


import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;

public abstract class CustomModEvent<T> {

    private final HashSet<Function<T, Boolean>> subscribers = new HashSet<>();

    public void addListener(Function<T, Boolean> action){
        subscribers.add(action);
    }

    public void removeListener(Function<T, Boolean> action){
        subscribers.removeIf(supplier -> supplier == action);
    }


    public void invoke(T info){
        Set<Function<T, Boolean>> tempCopy = Set.copyOf(subscribers);

            for (Function<T, Boolean> subscriber : tempCopy) {
                try {
                    Boolean finished = subscriber.apply(info);
                    if (finished == null) continue;
                    if (finished) removeListener(subscriber);
                } catch (Exception e){
                    System.out.println("Error encontrado en clase"+this.getClass().getName()+": "+e.getLocalizedMessage());
                    e.printStackTrace();
                }
            }

    }

    public void clearListeners(){
        subscribers.clear();
    }

}
