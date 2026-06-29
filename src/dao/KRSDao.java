/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.KRS;
import model.Course;
import model.Lecturer;
import model.Student;
/**
 *
 * @author ASUS
 */
public class KRSDao {
      private Connection connection;

    public KRSDao() {
        try {
            this.connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(KRSDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public int create(KRS krs, String nim) {

        try {
            String sql = "INSERT INTO krs(code,NIM,nidn,semester,score,grade) VALUES(?,?,?,?,?,?)";
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, krs.getCourse().getCode());
            stmt.setString(2, nim);
            stmt.setString(3, krs.getLecturer().getNidn());
            stmt.setInt(4, krs.getSemester());
            stmt.setDouble(5, krs.getScore());
            stmt.setString(6, krs.getGrade());
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public int update(KRS krs, String nim) {

        try {
            String sql = "UPDATE krs SET code=?,nidn=?,semester=?,score=?,grade=? WHERE NIM=?";
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setString(1, krs.getCourse().getCode());
            stmt.setString(2, krs.getLecturer().getNidn());
            stmt.setInt(3, krs.getSemester());
            stmt.setDouble(4, krs.getScore());
            stmt.setString(5, krs.getGrade());
            stmt.setString(6, nim);
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int delete(String nim) {
        try {
            String sql = "DELETE FROM krs WHERE NIM=?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            
            stmt.setString(1, nim);
            stmt.executeUpdate();
            return 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public List<KRS> getAll() {
    List<KRS> list = new ArrayList<>();

    CourseDAO courseDAO = new CourseDAO();
    LecturerDAO lecturerDAO = new LecturerDAO();
    StudentDAO studentDAO = new StudentDAO();

    try {
        String sql = "SELECT * FROM krs";
        PreparedStatement stmt = connection.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        
        while (rs.next()) {
           String nim = rs.getString("NIM");
           String code = rs.getString("code");
           String nidn = rs.getString("nidn");
           int semester = rs.getInt("semester");
           double score = rs.getDouble("score");

           Course course = courseDAO.search(code);
           Student student = studentDAO.search(nim);
            System.out.println(student);
           Lecturer lecturer = lecturerDAO.search(nidn);

           KRS krs = new KRS(course, score);
           krs.setStudent(student);
           krs.setLecturer(lecturer);
           krs.setSemester(semester);
           list.add(krs);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return list;
}
    public KRS search(String nim) {
    KRS krs = null;
    
    CourseDAO courseDAO = new CourseDAO();
    LecturerDAO lecturerDAO = new LecturerDAO();
    StudentDAO studentDAO = new StudentDAO();

    try {
        String sql = "SELECT * FROM krs WHERE NIM=?";
        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setString(1, nim);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            String code = rs.getString("code");
            String nidn = rs.getString("nidn");
            int semester = rs.getInt("semester");
            double score = rs.getDouble("score");
            String nimDB = rs.getString("NIM");
            
            Course course = courseDAO.search(code);
            Lecturer lecturer = lecturerDAO.search(nidn);
            Student student = studentDAO.search(nimDB);

            krs = new KRS(course, score);
            krs.setStudent(student);
            krs.setLecturer(lecturer);
            krs.setSemester(semester);
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return krs;
}
public List<KRS> getKRSByPage(int page, int limit) {
   List<KRS> list = new ArrayList<>();

    CourseDAO courseDAO = new CourseDAO();
    LecturerDAO lecturerDAO = new LecturerDAO();
    StudentDAO studentDAO = new StudentDAO();

    try {
        int offset = (page - 1) * limit;

        String sql = "SELECT * FROM krs LIMIT ? OFFSET ?";
        PreparedStatement stmt = connection.prepareStatement(sql);

        stmt.setInt(1, limit);
        stmt.setInt(2, offset);

        ResultSet rs = stmt.executeQuery();

        while (rs.next()) {
            String nim = rs.getString("NIM");
            String code = rs.getString("code");
            String nidn = rs.getString("nidn");
            int semester = rs.getInt("semester");
            double score = rs.getDouble("score");

            Course course = courseDAO.search(code);
            Lecturer lecturer = lecturerDAO.search(nidn);
            Student student = studentDAO.search(nim);

            KRS krs = new KRS(course, score);
            krs.setStudent(student);
            krs.setLecturer(lecturer);
            krs.setSemester(semester);

            list.add(krs);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return list;
}

public int countKRS() {
    int total = 0;

    try {
        String sql = "SELECT COUNT(*) AS total FROM krs";
        PreparedStatement stmt = connection.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            total = rs.getInt("total");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return total;
}
}
