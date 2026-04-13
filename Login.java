/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.login;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class Login {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter username: ");
        String username = input.nextLine();
        
        boolean usernameValid = false;
        
        if (username.contains("_")&&username.length() <= 5) {
        System.out.println("Username successfully captured.");
        
        }else{
        System.out.println("Username is not correctly captured; ensure that your username contains an underscore and is no more than five character in length.");
        
        System.out.print("Enter password: ");
        String password = input.nextLine(); 
        
        boolean hasUpper = false;
        boolean hasNumber = false;
        boolean hasSpecial = false;
        
        boolean passwordValid = false;
        
        if (password.length()>= 8) {
            
            for (int i = 0; i < password.length(); i++) {
                
                char c = password.charAt(i);
                
                if(Character.isUpperCase(c)) {
                    hasNumber = true;
                    
                }
                else if (Character.isDigit(c)) {
                    hasNumber = true;
                }
                else if(!Character.isLetterOrDigit(c)){
                    hasSpecial = true;
             
               }
            }
            if (hasUpper && hasNumber && hasSpecial) {
                System.out.println("Password successfully captured. ");
                passwordValid = true;
           
            }else {   
                System.out.println("Ensure the password contains atleast eight characters , a number, and a special character");
            }
        }else{ 
            System.out.println("Ensure the password contains atleast eight characters , a number, and a special character");
           }
        
        if (usernameValid && passwordValid) {
            System.out.println("Login successful.");
        }else{ 
            System.out.println("Login failed. ");
            
            System.out.print("Enter cell phone number: ");
            String phoneInput = input.nextLine();
            
            String phonePattern = "^\\+\\d{1,3}\\d{1,10}$";
            
            boolean numberValid = phoneInput.matches(phonePattern);
            
            if (numberValid) {
                System.out.println("Valid phone number captured successfully.");
            }else{
                System.out.println("Invalid phone number.");
                
                // Source: GeeksforGeeks. 2025
                //Validate phone numbers (with country code extension) using regular expression
                //Available at: https://www.geeksforgeeks.org/validate-phone-numbers-with-country-code-extension-using-regular-expression/
                //Accessed 10 April 2026
                
                String correctUsername = "user123";
                
                String correctPassword ="pass123";
                
                String firstName ="Dumisani";
                
                String lastName ="Dlamini";
                
                System.out.print("Enter username: ");
                
                String enteredUsername = input.nextLine();
               
                System.out.print("Enter password: ");
                
                String enteredPassword = input.nextLine();
                
                if(enteredUsername.equals(correctUsername) && enteredPassword.equals(correctPassword)) {
                    System.out.println("True");
                    System.out.println("Welcome " + firstName + "," + lastName+ " it is great to see you again.");
                }else {
                    System.out.println("False");
                    System.out.println("Username or password is incorrect");
                    
                    private String storedUsername;
                    private StoredPassword;
                    
                    public boolean checkUserName(String username) {
                        return username.contains("_") && username.length() <= 5;
                    }
                    
                    public boolean checkPasswordComplexity(String password) {
                        boolean hasUpper = false;
                        boolean hasNumber = false;
                        boolean hasSpecial = false;
                        
                        if (password.length()>= 8) {
                            
                            for(int i = 0; i < password.length(); i++) {
                                char ch = password.charAt(i);
                                
                                if (Character.isUpperCase(ch)) {
                                    hasUpper = true;
                                }else if (Character.isDigit(ch)) {
                                    hasNumber = true;
                                }else if (!Character.isLetterOrDigit(ch)) {
                                    hasSpecial = true;
                                }
                                
                            }
                        }
                    }
                    
                }
            }
            
        }
    }
System.out.print("Successful login");
input.close(); //login
    }
}
