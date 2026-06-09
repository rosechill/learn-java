package pzn.maven;

import com.google.gson.Gson;

public class App {
    public static void main(String[] args) {
        Gson gson = new Gson();

        Person person = new Person("Eko");
        String json = gson.toJson(person);

        System.out.println(json);
    }
}

// wish me luck

// can i do it ?

// if it's probably too good to be true
// it probably is