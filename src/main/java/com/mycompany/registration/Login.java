/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registration;

/**
 *
 * @author Phumelele
 */
public class Login {
    
    public String userName;
    public String password;
    public String cellPhone;
    public String firstName;
    public String lastName;
    public String enteredUser;
    public String enteredCell;
    public String enteredPass;
   
    
    
    public boolean checkUserName(){
        
        return userName !=null && userName.length() <= 5 && userName.contains("_");
    }
    
   public boolean checkPasswordComplexity() {
        if (password == null || password.length() < 8) return false;
        
        boolean hasUpper = false , hasDigit = false , hasSpecial = false;
        
        for (char ch : password.toCharArray()){
          if (Character.isUpperCase(ch)) hasUpper = true;
          else if (Character.isDigit(ch)) hasDigit = true;
          else if (!Character.isLetterOrDigit(ch)) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }
    
    
    public boolean checkCellPhoneNumber(){
        return cellPhone != null && cellPhone.matches("\\+\\d{1,3}\\d{10}");
    }
    
    public String registerUser(){
       StringBuilder response = new StringBuilder(); 
     if (!checkUserName()){
         return "Username is not correctly formatted, please ensure that your username contains an underscore and is more than 5 characters in length.";
         
     }else {
         response.append("Username successfully captured.\n");
     }
     if (!checkPasswordComplexity()){
         return "Password is not correctly formatted, please ensure that the password contains at least 8 characters, a capital letter, a number, and aspecial character";
         
     }else {
         response.append("Password successfully captured.\n");
     }
     
     if (checkCellPhoneNumber()){
         response.append("Cellphone number successfully registered");
     }else{
         response.append("Cellphone number incorrectly formatted or does not contain international code.");
     }
     return response.toString();
    }
    
    
    public boolean loginUser(){
        return userName != null && password != null && cellPhone != null && userName.equals(enteredUser) && password.equals(enteredPass) && cellPhone.equals(enteredCell);
                
    }
    
    public String returnLoginStatus(){
        if (loginUser()){
            return "Successful login\nWelcome " + firstName + ", " + lastName + ", " + "it is great to see you again";
    }else {
            return "A failed login\nUsername or Password incorrect, please try again";
        }
   
}
}
