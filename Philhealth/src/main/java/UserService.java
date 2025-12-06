/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Aboi
 */
public class UserService {
    private final User demoUser = new User("1234567890", "password123");

    public boolean validateLogin(String philhealthId, String password) {
        return philhealthId.equals(demoUser.getPhilhealthID()) &&
               password.equals(demoUser.getPassword());
    }
}


