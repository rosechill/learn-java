package com.learn.generic;

import com.learn.generic.model.Developer;
import com.learn.generic.model.Employee;
import com.learn.generic.model.Manager;

import java.util.ArrayList;
import java.util.List;

public class CovarianceDemo {

    public static void main(String[] args) {
        Employee[] employees = {new Employee(), new Employee()};
        printArray(employees);

        System.out.println("-----------");

        Developer[] developers = {new Developer(), new Developer()};
        printArray(developers);

        System.out.println("-----------");

        Manager[] managers = {new Manager(), new Manager()};
        printArray(managers);

        String s = "Generics";
        Object o = s;

        String[] sArray = {"Generics", "Collections"};
        Object[] objArray = sArray;

        List<String> sList = new ArrayList<>();
        List<Object> oList = new ArrayList<>();
//        sList = oList;

        Number[] numArray = {1, 2, 3};
        Object[] objectArray = numArray;
//        objectArray[0] = "String";

        List<Employee> employees1 = List.of(new Employee(), new Employee());
        printArray1(employees1);
        List<Developer> developers1 = List.of(new Developer(), new Developer());
//        printArray1(developers1);
    }

    public static void printArray(Employee[] employees) {
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }

    public static void printArray1(List<Employee> employees) {
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }
}
