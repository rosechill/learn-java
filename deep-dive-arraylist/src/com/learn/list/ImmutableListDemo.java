package com.learn.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ImmutableListDemo {

    public static void main(String[] args) {
        List<Integer> accountNums = new ArrayList<>();
        accountNums.add(32320);
        accountNums.add(32321);
        accountNums.add(32323);
        addTenDollars(accountNums);
        accountNums = Collections.unmodifiableList(accountNums);
        addTenDollars(accountNums);
    }

    private static List<Integer> addTenDollars(List<Integer> accountNums) {
        accountNums.add(54542);
        for (Integer account : accountNums) {
            System.out.println("Ten Dollars creditend into the account : " + account);
        }
        return accountNums;
    }
}
