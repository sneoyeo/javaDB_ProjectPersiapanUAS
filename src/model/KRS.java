/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import model.Lecturer;
import model.Course;

/**
 *
 * @author ASUS
 */
public class KRS {
    private Course course;
    private double score;
    private Lecturer lecturer;
    private int semester;
    private String grade;
    private Student student;
    
    public KRS(Course course, double score){
        this.course = course;
        this.score = score;
        this.grade = setGrade();
    }
    public void setLecturer(Lecturer lecturer){
        this.lecturer=lecturer;
    }
    public void setSemester(int semester){
        this.semester=semester;
    }
    public Lecturer getLecturer(){
        return lecturer;
    }
    public void setStudent(Student student){
        this.student = student;
    }
    public Student getStudent(){
        return student;
    }
    public Course getCourse(){
        return course;
    }
    public double getScore (){
        return score;
    }
    public String getGrade (){
        return grade;
    }
    public int getSemester(){
        return semester;
    }
    public String setGrade () {
        if(score >= 85)
            return "A";
        else if (score >= 75)
            return "B";
        else if(score >= 60)
            return "C";
        else
            return"D";
    }
}
