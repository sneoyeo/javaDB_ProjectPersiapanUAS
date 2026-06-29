/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import dao.KRSDao;
import java.util.List;
import model.KRS;
/**
 *
 * @author ASUS
 */
public class KRSController {
    private KRSDao KRSDao = new KRSDao();
    
    public int create(KRS krs, String nim){
        if(krs.getScore()<0 || krs.getScore()>100){
            return -1;
        }
        return KRSDao.create(krs,nim);
    }
    public int update(KRS krs,String nim){
        if(krs.getScore()<0 || krs.getScore()>100){
            return -1;
        }
        return KRSDao.update(krs,nim);
    }
    public int delete(String nim){
        if(nim.trim().isEmpty()){
            return -1;
        }
        return KRSDao.delete(nim);
    }
    public List<KRS> getAll() {
        return KRSDao.getAll();
    }
    public KRS search(String nim) {
        if (nim.trim().isEmpty()) {
            return null;
    }
        return KRSDao.search(nim);
    }
    public List<KRS> getKRSByPage(int page, int limit) {
        return KRSDao.getKRSByPage(page, limit);
    }
    public int countKRS() {
        return KRSDao.countKRS();
    }
}
