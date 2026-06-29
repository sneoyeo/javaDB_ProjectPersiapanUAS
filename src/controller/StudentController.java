/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.StudentDAO;
import java.util.List;
import model.Student;
import java.sql.SQLException;
/**
 *
 * @author ASUS
 */
public class StudentController {
   private StudentDAO studentDAO = new StudentDAO();

    public StudentController() {
    }
    public int create(Student student) {
        if (student.getName().trim().length() <3){
        return -1;
        }
        if(!student.getNim().startsWith("10")){
            return -2;
        }
         if (student.getProdi().trim().isEmpty()) {
            return -3;
        }
        student.setName(student.getName().trim());
        return studentDAO.create(student);
    }
    public List<Student> getStudent() {
        return this.studentDAO.getStudent();
    }
    public List<Student> getStudentByPage(int page, int limit) {
        return studentDAO.getStudentByPage(page, limit);
    }
    public int countStudent() {
        return studentDAO.countStudent();
    }
    public int update(Student student, String nim) {
        if (student.getName().trim().length() < 3) {
            return -1;
        }
        student.setName(student.getName().trim());
        return studentDAO.update(student, nim);
        }
    public int delete(String nim) {
        if (nim == null || nim.trim().isEmpty()) {
            return -1;
        }
        return studentDAO.delete(nim);
    }
    public Student search(String nim){
        if (nim.trim().isEmpty()) {
            return null;
        }
        return studentDAO.search(nim);
    }   
    public List<Student> getStudent(int page, int limit){
        return studentDAO.getStudent(page, limit);
    }
}   
