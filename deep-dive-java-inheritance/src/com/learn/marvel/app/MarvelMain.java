package com.learn.marvel.app;

import com.learn.marvel.heroes.IronMan;

public class MarvelMain {

    public static void main(String[] args) {
        IronMan ironMan = new IronMan();
        ironMan.eat("Taco");
        ironMan.walk();
        ironMan.sleep();
        ironMan.usePower();
    }
}
