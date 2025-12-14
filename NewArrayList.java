package ru.mirea.chuk;
import java.util.ArrayList;

public class NewArrayList {
    public static void main(String[] args) {
        ArrayList<String> states = new ArrayList<String>();

        states.add("The Fool");
        states.add("The Magician");
        states.add("The High Priestess");
        states.add("The Empress");

        states.add(4, "The Hierophant");

        System.out.println(states.get(4));

        states.add(5, "The Emperor");
        System.out.printf("There are %d items in the list%n", states.size());
        for (String state : states) {
            System.out.println(state);
        }if(states.contains("The Fool")) {
            System.out.println("The list contains the card The Fool");
        }
        states.remove("The Fool");
        states.remove(0);

        Object[] countries = states.toArray();
        for(Object state : countries) {
            System.out.println(state);
        }
    }
}