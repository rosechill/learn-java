package pgn.collection;

import pgn.collection.data.Person;
import pgn.collection.data.PersonComparator;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetApp {
    public static void main(String[] args) {

        SortedSet<Person> people = new TreeSet<>(new PersonComparator().reversed());

        people.add(new Person("Eko"));
        people.add(new Person("Budi"));
        people.add(new Person("Joko"));

        for (var person : people) {
            System.out.println(person.getName());
        }
    }
}
