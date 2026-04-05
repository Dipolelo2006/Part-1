/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package userregistration;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class UserRegistration {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input= new Scanner(System.in);
        //===================================
        //(a) USERNAME
        //===================================
        System.out.println("Enter the user's name:");
        String username = input.nextLine();
        
        if(username.contains("_") && username.length() <= 5) {
            System.out.println("Username successfully captured.");
        }else{
            System.out.println("Username is not formatted correctly.");
            System.out.println("Please ensure that it contains an underscore and it is not more than five characters.");
        }
        
        //=================================
        // (a) PASSWORD
        //=================================
        System.out.println("Enter the password:");
        String password = input.nextLine();
        
        boolean hasUppercase = false;
        boolean hasNumber = false;
        boolean hasSpecialCharacter = false;
        
        for(int i=0; i< password.length(); i++){
            char ch=password.charAt(i);
            
            if(Character.isUpperCase(ch)){
                hasUppercase = true;
            }else if(Character.isDigit(ch)){
                hasNumber = true;
            }else if(!Character.isLetterOrDigit(ch)){
                hasSpecialCharacter = true;
            }
               
        }
        if(password.length() >= 8 && hasUppercase && hasNumber && hasSpecialCharacter){
            System.out.println("Password successfully captured.");
        }else{
            System.out.println("Password is not formatted correctly.");
            System.out.println("Please ensure that the password contains atleast eight characters, capital letter, a number and a special character.");
        }
        //=============================================
        //(b) PHONE NUMBER
        //=============================================
        System.out.println("\nEnte phone number:");
        String phone=input.nextLine();
        if(phone.startsWith("+27") && phone.length()==12){
            System.out.println("Phone number successfully added.");
        }else{
            System.out.println("Phone number is not formatted correctly, it does not contain international code.");
        }
    }
    
}
