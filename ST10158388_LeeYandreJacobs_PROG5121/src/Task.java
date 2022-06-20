/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
import java.util.Scanner;
import javax.swing.JOptionPane;
/**
 *
 * @author ST10158388
 */
public class Task {
   
                           
        
     public static boolean checkTaskDescription(String taskDescription) {//method checks the length of task Description entered by the user
        boolean descLength = false;
                           
      if(taskDescription.length()<50) {//task description should be less than 50 characters in length
         descLength = true;
}
     return descLength;
        }
     
     public static String createTaskId(String taskName,String devDetails,int taskNo ){//method creates a task Id
    
     //takes the first two letters of the task name and converts it to uppercase then joins the task number and takes the last three letters of the users name and converts it to uppercase    ;
     
     return taskName.substring(0,2).toUpperCase()
             + ":" + taskNo + 
             ":" +devDetails.substring(devDetails.length()-3).toUpperCase();
     
     } 
     public static String printTaskDetails(String taskStatus,String devDetails,String taskName,int taskNo,String taskDescription,int taskDuration,String taskId ){//method returns the details of each task
        String taskDetails ="Developer details: " +taskStatus+"\n "+"Task Status: "+devDetails+"\n "+"Task Number: "+taskNo+"\n "+"Task Name: "+
                taskName+"\n "+"Task Description: "+taskDescription+"\n "+"Task Id: "+taskId+"\n "+"Task Duration: "+taskDuration;
         return taskDetails;
     }
     
     public static Integer returnTotalHours(int taskDuration,int totalHours){//method returns the total combined hours of all entered task
                 
         totalHours += taskDuration;//total duration hours for specified number of task
         return totalHours;
                 
     }
   
}
        