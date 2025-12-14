package ru.mirea.chuk;
import java.util.ArrayList;
public class CollectionApp {
    public static void main(String[] args) {
        ArrayList<String> states = new ArrayList<String>();
        states.add("Germany");
        states.add("France");
        states.add("UK");
        states.add("Spain");
        states.add(1, "Italy");

        System.out.println(states.get(1));
        states.add(1, "Denmark");

        System.out.println("There are %d items in the list \n" + states.size());
        for (String state : states) {
            System.out.println(state);
        }if(states.contains("Germany")) {
            System.out.println("The list contains the state of Germany");
        }
        states.remove("Germany");
        states.remove(0);
        
        Object[] countries = states.toArray();
        for(Object state : countries) {
            System.out.println(state);
        }
    }
}
