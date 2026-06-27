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
        return LecturerDAO.create(lecturer);
    }

    public int update(Lecturer lecturer) {
        return LecturerDAO.update(lecturer);
    }

    public int delete(String nidn) {
        return LecturerDAO.delete(nidn);
    }
}


