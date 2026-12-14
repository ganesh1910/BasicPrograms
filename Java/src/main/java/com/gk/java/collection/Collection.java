package com.gk.java.collection;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Collection {
    public static void main(String[] args) {
        List<Person> persons = new ArrayList<>();
        persons.add(new Person("C1", "Pizza", "100"));
        persons.add(new Person("C2", "Parata", "300"));
        persons.add(new Person("C3", "Pizza", "150"));
        persons.add(new Person("C1", "Magi", "250"));

        Map<String, Integer> totals = persons.stream()
                .collect(Collectors.groupingBy(
                        Person::getName,
                        Collectors.summingInt(p -> Integer.parseInt(p.getAmount()))
                ));

        System.out.println(totals);
    }


}

class Person {
    String name;
    String order;
    String amount;

    public Person(String name, String order, String amount) {
        this.name = name;
        this.order = order;
        this.amount = amount;
    }

    public String getName() {
        return name;
    }

    public String getOrder() {
        return order;
    }

    public String getAmount() {
        return amount;
    }
}
