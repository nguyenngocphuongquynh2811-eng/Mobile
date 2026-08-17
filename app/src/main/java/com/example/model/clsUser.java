package com.example.model;

public class clsUser {
    private String ma;
    private String ten;
    private String pass;
    private String phone;
    public clsUser(){

    }

    public clsUser(String ma, String ten, String pass,String phone) {
        this.ma = ma;
        this.ten = ten;
        this.pass = pass;
        this.phone=phone;
    }

    public String getMa() {
        return ma;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String ma) {
        this.phone = phone;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    @Override
    public String toString() {
        return getMa()+"\t"+getTen()+"\t"+getPass()+"\t"+getPhone();
    }
}
