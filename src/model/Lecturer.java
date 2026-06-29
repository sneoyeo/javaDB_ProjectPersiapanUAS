/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import model.Person;

/**
 *
 * @author ASUS
 */
public class Lecturer extends Person {
    private String nidn;
    private String expertise;
    
    public Lecturer (String idCard,
                     String name,
                     String nidn,
                     String expertise){
        
        super (idCard, name);
        this.nidn = nidn;
        this.expertise = expertise;
    }
    
    public String getName(){
        return name;
    }
    public String getNidn(){
        return nidn;
    }
    public void setNidn(){
        this.nidn=nidn;
    }
    public String getExpertise(){
        return expertise;
    }
    public void setExpertise(String expertise){
        this.expertise=expertise;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setNidn(String nidn){
        this.nidn = nidn;
    }
    public void setIdCard(String idCard){
        this.idCard = idCard;
}
@Override
    public String toString(){
        return this.name;
    }
}
