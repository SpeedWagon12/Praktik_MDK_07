package com.examples.tasks.first;

import java.util.ArrayList;

public class LostAndFoundOffice {
    // создайте список things
    public static ArrayList<Object> things = new ArrayList<>();

    public static void put(Object element){
        if (element != null)
            things.add(element);
    }

    public static boolean check(Object target){
        if (target == null){
            return false;
        }
        else {
            for (Object object : things) { // логика проверки вещи в списке
                if (object.equals(target)) {
                    return true;
                }
            }
        }
        return false;
    }
}
