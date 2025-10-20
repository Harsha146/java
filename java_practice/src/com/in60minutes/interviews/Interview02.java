package com.in60minutes.interviews;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

class Person{
    private String name;
    private int age;
    public Person(String name,int age){
        this.name=name;
        this.age=age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
public class Interview02 {
    public static void main(String[] args) {
        List<Person> person = Arrays.asList(
          new Person("Raju",27),
                new Person("Abc",34),
                new Person("Zse",29),
                new Person("Bcd",49),
                new Person("Dwe",53)
        );
        Double avg = person.stream()
                .mapToInt(Person::getAge)
                .average()
                .orElse(0.0);
        System.out.println(avg);
    }
}
