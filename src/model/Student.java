/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import model.Person;
import model.KRS;
import java.util.ArrayList;

/**
 *
 * @author ASUS
 */

public class Student extends Person {

    private String nim;
    private String name;
    private String prodi;
    private String idCard;
    private ArrayList<KRS> krslist;
    private int limit = 10;
   
    public Student(String idCard, String name, String nim, String prodi) {
        super(idCard, name);
    
    this.nim = nim;
    this.prodi = prodi;
    this.name =name;
    this.idCard = idCard;
    krslist = new ArrayList<>();
}

@Override
public String toString (){
    return this.name;
}
public String getNim(){
    return nim;
}
public String getName(){
    return name;
}
public String getProdi() {
    return prodi;
}
public void addKRS(KRS krs){
    krslist.add(krs);
}
public void setName(String name){
    this.name = name;
}
public void setNim(String nim){
    this.nim = nim;
}

public void setProdi(String prodi){
    this.prodi = prodi;
}

public void setIdCard(String idCard){
    this.idCard = idCard;
}
}