package pgn.collection;

import pgn.collection.data.Person;

import java.util.List;

public class MutableApp {
    public static void main(String[] args) {

        Person person = new Person("Eko");

        person.addHobby("game");
        person.addHobby("coding");

        doSomethingWithHobbies(person.getHobbies());
        for (var hobby : person.getHobbies()) {
            System.out.println(hobby);
        }

    }

    public static void doSomethingWithHobbies(List<String> hobbies) {
//        hobbies.add("Bukan hobby"); gaboleh
    }
}
