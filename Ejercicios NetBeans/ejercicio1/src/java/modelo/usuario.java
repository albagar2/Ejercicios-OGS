package modelo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


public class usuario {

    String nameuser;
    String passwd;

    public usuario(String name, String pass) {
        this.nameuser = name;
        this.passwd = pass;
    }

    public String getNameuser() {
        return nameuser;
    }

    public String getPasswd() {
        return passwd;
    }

}
