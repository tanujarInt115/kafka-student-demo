package com.example.kafka;

public class Student {
    private  int id;
    private String name;
    public Student(int id,String name)
    {
        this.id=id;
        this.name=name;
    }
    public String getName()
    {
        return  name;
    }
    public  int getId()
    {
        return id;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
