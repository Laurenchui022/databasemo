/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Aboi
 */

    public class Account {
    private String fname;
    private String lname;
    private String mname;
    private String email;
    private String number;
    private String password;

    public Account(String fname, String lname, String mname, 
                   String email, String number, String password) {
        this.fname = fname;
        this.lname = lname;
        this.mname = mname;
        this.email = email;
        this.number = number;
        this.password = password;
    }

    public String getFname() { return fname; }
    public String getLname() { return lname; }
    public String getMname() { return mname; }
    public String getEmail() { return email; }
    public String getNumber() { return number; }
    public String getPassword() { return password; }
}

    
    

