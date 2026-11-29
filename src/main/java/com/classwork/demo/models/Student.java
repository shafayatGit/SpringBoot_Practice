package com.classwork.demo.models;

import java.io.Serializable;

public class Student implements Serializable {
//    private String name;
//    private int id;
//    private double cgpa;
//
//    public Student(String name,int id,double cgpa){
//        this.name=name;
//        this.id=id;
//        this.cgpa=cgpa;
//
//    }
//
//    public String getName(){
//        return name;
//    }
//
//    public void setName(String name){
//        this.name=name;
//    }
//
//    public int getId(){
//        return id;
//
//    }
//
//
//    public void setId(int id){
//        this.id=id;
//
//    }
//
//    public double getCgpa(){
//
//        return cgpa;
//
//    }
//
//    public void setCgpa(double cgpa){
//
//        this.cgpa=cgpa;
//
//    }

    private String studentName;
    private int studentId;
    private double cgpa;

    public Student(String studentName, int studentId, double cgpa) {
        this.studentName = studentName;
        this.studentId = studentId;
        this.cgpa = cgpa;
    }

    public String getName(){
        return studentName;
    }
    public void setName(String studentName){
        this.studentName = studentName;
    }

    public int getId(){
        return studentId;
    }
    public void setId(int studentId){
        this.studentId = studentId;
    }

    public double getCgpa(){
        return cgpa;
    }
    public void setCgpa(double cgpa){
        this.cgpa = cgpa;
    }



}
