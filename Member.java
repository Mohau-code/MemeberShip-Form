/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package za.ac.tut.memebership;

/**
 *
 * @author Hefs Consulting
 */
public class Member {
  
    private String name;
    private String surname;
    private String idNo;
    private String gender;
    private String contactType;
    private Boolean isPersonalTrainerNeeded;

    public Member(String name, String surname, String idNo, String gender, String contactType, Boolean isPersonalTrainerNeeded) {
        this.name = name;
        this.surname = surname;
        this.idNo = idNo;
        this.gender = gender;
        this.contactType = contactType;
        this.isPersonalTrainerNeeded = isPersonalTrainerNeeded;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setIdNo(String idNo) {
        this.idNo = idNo;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setContactType(String contactType) {
        this.contactType = contactType;
    }

    public void setIsPersonalTrainerNeeded(Boolean isPersonalTrainerNeeded) {
        this.isPersonalTrainerNeeded = isPersonalTrainerNeeded;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getIdNo() {
        return idNo;
    }

    public String getGender() {
        return gender;
    }

    public String getContactType() {
        return contactType;
    }

    public Boolean getIsPersonalTrainerNeeded() {
        return isPersonalTrainerNeeded;
    }
    
    
}
