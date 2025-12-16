package co.istad.generictype.oop;

public class Person {
    private String name;
    private String gender;
    private Integer age;

    public Person(){}

    public Person(String name, String gender, Integer age) {
        this.name = name;
        this.gender = gender;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public Integer getAge() {
        return age;
    }
}
