/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import dao.CourseDAO;
import java.util.List;
import model.Course;
/**
 *
 * @author ASUS
 */
public class CourseController {
    private CourseDAO courseDAO = new CourseDAO();
    
    public List<Course> getAll(){
        return courseDAO.getAll();
    }
    public int create(Course course) {
         if (course.getCode().trim().isEmpty()) {
            return -1;
        }
        if (course.getCourseName().trim().length() < 3) {
            return -2;
        }
        if (course.getSKS() < 2 || course.getSKS() > 4) {
            return -3;
        }
        if (course.getSemester() < 1 || course.getSemester() > 8) {
            return -4;
        }
            course.setCode(course.getCode().toUpperCase());
            return courseDAO.create(course);
    }
    public int update(Course course, String code) {
        if (course.getCourseName().trim().length() < 3) {
            return -2;
        }
        if (course.getSKS() < 2 || course.getSKS() > 4) {
            return -3;
        }
        if (course.getSemester() < 1 || course.getSemester() > 8) {
            return -4;
        }
        return courseDAO.update(course, code);
    }
    public int delete(String code) {
        if (code == null || code.trim().isEmpty()) {
            return -1;
        }
        return courseDAO.delete(code);
    }
    public Course search(String code){
        if(code.trim().isEmpty()){
            return null;
    }
        return courseDAO.search(code);
    }
    public List<Course> getCourseByPage(int page,int limit){
        return courseDAO.getCourseByPage(page, limit);
    }
    public int countCourse(){
        return courseDAO.countCourse();
    }
}
