package pzn.generic.application;

import pzn.generic.Pair;

public class PairApp {
    public static void main(String[] args) {

        Pair<String, Integer> pair = new Pair<String, Integer>("asd", 1);

        System.out.println(pair.getFirst());
        System.out.println(pair.getSecond());
    }
}
