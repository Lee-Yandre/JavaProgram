/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

//import static Task.checkTaskDescription;
//import static Task.createTaskId;
//import static Task.printTaskDetails;


import java.util.Scanner;
import javax.swing.JOptionPane;
/**
 *
 * @author ST10158388
 */
public class Login {
    int totalHours=0;
   
     
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         String username,password,firstName,lastName;//Declaring global variables that will be used in my class
         String loginUsername,loginPass;
         int totalHours=0;
         Scanner input = new Scanner(System.in);
         
         System.out.println("Enter your First name");//Asking user to input their credentials
         firstName= input.nextLine();
         System.out.println("Enter your Last name");
         lastName= input.nextLine();
         
         System.out.println("Create a username.Eg.Zed_4");//askng user to create a username
         username= input.nextLine();
         
         if(checkUserName(username)==true) {//Checking whether username meets conditions set in the checkUsername method in order to capturethe username
               System.out.println("Username successfully captured ");
               }
           else { 
              System.out.println("Username is not correctly formatted,please ensure that your username contains an underscore"
                + " and is no more than 5 characters in length.");
              }
         System.out.println("Create a password.Eg.Zed4@Comp"); //letting user create a password     
         password= input.nextLine(); 
                                                   
        if(checkPasswordComplexity(password)== true) {//Checking whether the password the user created meets the password complexity conditions in the checkPasswordComplexity method            
              System.out.print("Password successfully captured");
            }
        else {
              System.out.print(" Password is not correctly formatted,please ensure that the password contains at least 8"
               + " characters,a capital letter, a number and a special character.");
             }

        System.out.println(registerUser(password,username));
           
        System.out.println("________________________________");
        System.out.println("LOGIN");
            
            System.out.println("Enter your username to login");//asking user to login in with the username they created for their registration
            loginUsername= input.nextLine();
            
            System.out.println("Enter your password to login");//asking user to login in with the password they created
            loginPass= input.nextLine();
                                          
        loginUser(username,password,firstName,lastName,loginUsername,loginPass);//calling the loginUser method
             
        returnLoginStatus(username,password,loginUsername,loginPass);//calling the returnLoginStatus method 
        
           String options =JOptionPane.showInputDialog("Welcome to EasyKanban \n Choose your option: \n Option 1)Add task \n Option 2)Show report \n Option 3)Quit");
            int task = Integer.parseInt(options);//converting string for user to enter an integer value
    
     while (task != 3){
     if (task == 1){//condition when user selects the first option
            String numTask =JOptionPane.showInputDialog("How many task would you like to add?");
           
            
            int noOfTask = Integer.parseInt(numTask);//arrays being created from variables
            String[] devDetails = new String[noOfTask];
            String[] taskName = new String[noOfTask];
            String[] taskId = new String[noOfTask];
            int[] duration = new int[noOfTask];
            String[] taskStatus = new String[noOfTask];
                                  
            
            for (int s = 0  ; s <= noOfTask;s++){//loops through until specified number of task are complete    
            
             taskName[s]=JOptionPane.showInputDialog("Please enter product name: ");
                        
            int taskNo = (s);
            JOptionPane.showMessageDialog(null,"Task number : " + taskNo );
                
            String taskDescription =JOptionPane.showInputDialog("Add your task description:  ");  
             
                if (Task.checkTaskDescription(taskDescription)== true){//checking whether checkTaskDescription method is met and displaying results
                    JOptionPane.showMessageDialog(null,"Task successfully captured");
                }
                else {
                    JOptionPane.showMessageDialog(null,"Please enter a task description of less than 50 characters ");
            }
            devDetails[s] =JOptionPane.showInputDialog("Enter your first name and last Name:  ");  
                                   
             String taskDuration = JOptionPane.showInputDialog("Estimated duration time (hours): ");  
              duration[s] = Integer.parseInt( taskDuration);
           
          
             taskId[s] = (Task.createTaskId(taskName[s], devDetails[s], taskNo));                 
             
             taskStatus[s] =JOptionPane.showInputDialog("What is the status of yout task : \n Status 1)To do \n Status 2)Done \n Status 3)Doing");
            int status = Integer.parseInt(taskStatus[s]);
            
            if (status ==1){
                taskStatus[s] = "To do";
            }
            else if (status ==2){
                taskStatus[s] = "Done";
            }
           else if (status ==3){
                taskStatus[s] = "Doing";
            }
           else {
               JOptionPane.showInputDialog("Invalid input please enter numbers 1,2 OR 3 ");
           }
            
            String displayTaskDetails=Task.printTaskDetails(taskName[s],taskStatus[s], devDetails[s], taskNo, taskDescription, duration[s], numTask);
            JOptionPane.showMessageDialog(null,displayTaskDetails);//calling printTaskDetails method and displaying outputs from method
            int allHours=Task.returnTotalHours(duration[s],totalHours);
            JOptionPane.showMessageDialog(null,allHours + "Hours");
                      
         }
            ShowReport.devDetails=devDetails;
            ShowReport.duration=duration; //calling arrays from showReport class
            ShowReport.taskName=taskName;
            ShowReport.taskId=taskId;
            ShowReport.taskStatus=taskStatus;
            
     }
     
    
  
    
    if (task == 2){
          String arrayOpt = JOptionPane.showInputDialog("What action would you like to perform?: \n a.Display the developer,Task Names and Task Duration for all tasks"
            + "with the status of done. \n b.Display the developer and duration of the class with the longest duration. \n c.Search for a task with"
            + "a Task Name and display the Task Name,Developer and Task status. \n d.Search for all taks assigned to a developer and display and display"
            + "the Task Name and Task status. \n e.Delete a Task using the Task name. \n f.Display  report that lists the full details of all captured"
            + "tasks."); 
          // int optionsA = Integer.parseInt(arrayOpt);
           if (arrayOpt.equals("a")){
              
              JOptionPane.showMessageDialog(null,ShowReport.statusOfDone());
           }
           else if (arrayOpt.equals("b")){
      
             JOptionPane.showMessageDialog(null,ShowReport.longestDuration());
             
      }
    
   
        else if (arrayOpt.equals("c")){               
            String nameOFtask =JOptionPane.showInputDialog("Task name you would like to search");
             JOptionPane.showMessageDialog(null,ShowReport.searchTaskName(nameOFtask));
        
    }
    
        else if (arrayOpt.equals("d")){
           String developer =JOptionPane.showInputDialog("Name of developer you would like to search");
           JOptionPane.showMessageDialog(null,ShowReport.searchTaskStatus(developer));
        }
          
    
         
      
        else if (arrayOpt.equals("e")){
        String nameOFtask =JOptionPane.showInputDialog("Name of task you want to delete");
        JOptionPane.showMessageDialog(null,ShowReport.deleteTask(nameOFtask));
     }
        else if (arrayOpt.equals("f")){
            JOptionPane.showMessageDialog(null,ShowReport.displayReport());
            
        }
        
    
     else
      {
               JOptionPane.showInputDialog("Please select correct alphabetic option ");
          }

     }
    
     
     else if (task == 3){
        JOptionPane.showMessageDialog(null,"QUIT");
     }
     
     else {
               JOptionPane.showInputDialog("Invalid input please enter numbers 1,2 OR 3 ");
           }
     
    }
    
        }
          
    public static boolean checkUserName(String username) {//creating a method to check whether username meets the conditions

        boolean name = false;
        boolean underScore = false;

        for(int s=0; s<username.length(); s++) {
            if(username.charAt(s)=='_') {//checking that username should have an unerscore
 
              underScore = true;
          }
    }
                if(username.length()<=5) {//checking that username is not longer than 5 characters in length
         name = true;
}
        if(name && underScore) {//evaluating to true if the usernme meets both conditions
               return true;
     }
     return  false;
 }
                                                            
    public static boolean checkPasswordComplexity(String password) {//method checking whether the password users created meets the password complexity 
               
        boolean passLength = false;
        boolean upperCase = false;
        boolean digit = false;
        boolean specialChar = false;      

        if(password.length() >=8) {//checking that password is not less than 8 characters in length
            passLength = true;
        }
               
        for(int i = 0; i<password.length(); i++) {

           
            if(password.charAt(i)>=65 && password.charAt(i)<=90) {//checking that password contains Uppercase
                upperCase = true;
            }
            if(password.charAt(i)>=48 && password.charAt(i)<=57) {//checking that password has a digit
                digit = true;
            }

            if(password.charAt(i)>=33 && password.charAt(i)<=37 || password.charAt(i)>=58 && password.charAt(i)<=64
                || password.charAt(i)>=91 && password.charAt(i)<=96 || password.charAt(i)>=123 && password.charAt(i)<=126) {
                specialChar = true;//checking that password contins special characters
            }
            
         }
         if(passLength && upperCase  && digit && specialChar) {//evaluates to true if all conditions are met
                    return true;
         }
         return false;
 }
    public static String registerUser(String username, String password) {//returns registration status
              
        if(!checkUserName(username) ) {//indicates what happens if username conditions are not met from checkUserName
             return " The username is incorrectly formatted";
             
        }
        if(!checkPasswordComplexity(password) ) {//indicates what happens if password conditions are not met from checkPasswordComplexity
             return "The password does not meet the complexity requirements";
        }
        if(checkUserName(username) && checkPasswordComplexity(password)  ) {//indicates what happens when conditons from both methods are met
            return " The two above conditions have been met and the user has been registered successfully.";
        }
       return null;
  }

public static boolean loginUser(String username,String password,String firstName,String lastName,String loginUsername, String loginPass) {//checking that username and password created for registration iused for login
        
       if (loginUsername.equals(username)&& loginPass.equals(password)){//checking if registrtion username is the same as the login username and registration password ist the same as the login password
           System.out.println("Welcome"+" " +firstName + " " + lastName +" it is great to see you again.");
           return true;
       }
       else{
           System.out.println("Username or password is incorrect");
       }
       return false;
}

    
   public static String returnLoginStatus(String username,String password,String loginUsername, String loginPass) {//returning login status after using password and username to login

        if(loginUsername.equals(username) && loginPass.equals(password)) {
            return "A successful login";
        }
        else {
            return"A failed login";
            }

   }
}




   
     
    