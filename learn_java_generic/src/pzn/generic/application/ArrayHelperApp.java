package pzn.generic.application;

import pzn.generic.util.ArrayHelper;

public class ArrayHelperApp {
    public static void main(String[] args) {

        String[] names = {"bagas", "adit", "eko", "ken", "kha", "shibal"};
        Integer[] numbers = {1,2,3,4,5,6,7,9};

        System.out.println(ArrayHelper.count(names));
        System.out.println(ArrayHelper.count(numbers));
    }
}
