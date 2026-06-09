package com.learn.newapi;

import java.time.Duration;
import java.time.Period;

public class MultiDivNegateDemo {

    public static void main(String[] args) {
        Duration origiinalDuration = Duration.ofMinutes(30);
        Duration multipliedDuration = origiinalDuration.multipliedBy(3);
        Duration dividedDuration = origiinalDuration.dividedBy(2);
        Duration negatedDuration = origiinalDuration.negated();


        Period origiinalPeriod = Period.ofDays(3);
        Period multipliedPeriod = origiinalPeriod.multipliedBy(3);
        Period negatedPeriod = origiinalPeriod.negated();

    }

}
