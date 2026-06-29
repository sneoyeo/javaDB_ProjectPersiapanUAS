/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import dao.LecturerDAO;
import java.sql.SQLException;
import java.util.List;
import model.Lecturer;

/**
 *
 * @author ASUS
 */
public class LecturerController {
   private LecturerDAO LecturerDAO = new LecturerDAO();

    public List<Lecturer> getAll() {
        return LecturerDAO.getAll();
    }
    public int create(Lecturer lecturer) {
        if (lecturer.getidCard().trim().isEmpty()) {
            return -1;
        }
        if (lecturer.getName().trim().length() < 3) {
            return -2;
        }
        if (!lecturer.getNidn().matches("\\d{6}")) {
            return -3;
        }
        if (lecturer.getExpertise().trim().isEmpty()) {
            return -4;
        }
        lecturer.setName(lecturer.getName().trim());
        lecturer.setExpertise(lecturer.getExpertise().trim());
        return LecturerDAO.create(lecturer);
    }
    public int update(Lecturer lecturer) {  
        if (lecturer.getName().trim().length() < 3) {
            return -2;
        }
        if (!lecturer.getNidn().matches("\\d{6}")) {
            return -3;
        }
        if (lecturer.getExpertise().trim().isEmpty()) {
            return -4;
        }
        lecturer.setName(lecturer.getName().trim());
        lecturer.setExpertise(lecturer.getExpertise().trim());
        return LecturerDAO.update(lecturer);
    }
    public int delete(String nidn) {
        if (nidn == null || nidn.trim().isEmpty()) {
            return -1;
        }
        return LecturerDAO.delete(nidn);
    }
    public Lecturer search(String nidn) {
    if (nidn.trim().isEmpty()) {
        return null;
    }
    return LecturerDAO.search(nidn);
    }
    public List<Lecturer> getLecturerByPage(int page,int limit){
    return LecturerDAO.getLecturerByPage(page, limit);
    }
    public int countLecturer(){
    return LecturerDAO.countLecturer();
    }
}
