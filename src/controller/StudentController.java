/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.StudentDAO;
import java.util.List;
import model.Student;
/**
 *
 * @author ASUS
 */
public class StudentController {
   private StudentDAO studentDAO = new StudentDAO();

    public StudentController() {
    }
    public int create(Student student) {
        return this.studentDAO.create(student);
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
        return this.studentDAO.update(student, nim);
    }
    public int delete(String nim) {
        return this.studentDAO.delete(nim);
    }
    public Student search(String nim){
        return this.studentDAO.search(nim);
    }   
    public List<Student> getStudent(int page, int limit){
        return studentDAO.getStudent(page, limit);
    }   
}
