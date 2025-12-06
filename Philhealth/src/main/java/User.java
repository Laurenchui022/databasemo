/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Aboi
 */
public class User {
    private final String philhealthId;
    private final String password;

    public User(String philhealthID, String password) {
        this.philhealthId = philhealthID;
        this.password = password;
    }

    public String getPhilhealthID() {
        return philhealthId;
    }

    public String getPassword() {
        return password;
    }
    
}
