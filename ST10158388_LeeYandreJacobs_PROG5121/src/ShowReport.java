
import javax.swing.JOptionPane;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author ST10143927
 */
public class ShowReport {
    public static int[] duration;
   
    
    public static String[] taskId;
    public static String[]  taskName;
    public static String[] taskStatus;
    public static String[] devDetails;
    
    public static String statusOfDone(){//method checks for task with status of Done and shows all details
    String statusDone = null;
     for (int s = 0  ; s < taskStatus.length;s++){
         if (taskStatus.equals("Done")){
          
          statusDone = devDetails[s]+taskName[s]+duration[s];
                       
    }
     }
         return statusDone; 
     
     
     }
     public static String longestDuration(){// method checks for task with the longest duration
         int longest = duration[0];
         int index = 0;
         String dev = null;
         for (int s = 0  ; s < duration.length;s++){
            if (duration[s]>longest){
                    longest=duration[s];
                    index =s;
            
          }
            
     }
      dev = devDetails[index]+longest;
     return dev;
     }
     public static String searchTaskName(String nameOFtask){//method search for a task with a specific name 
      String taskSearch = null;
     
      for (int s = 0  ; s < taskName.length;s++) {
           if (nameOFtask.equals(taskName[s])){
          
             taskSearch = "Task Name:"+taskName[s] + " \n" +"Developer:"+devDetails[s] + " \n" +"Task Status: "+ taskStatus[s]; 
     }
         
     }
    
     return taskSearch;
}
     
     public static String searchTaskStatus(String developer){//method searches for a developer and displays all there task
         String allTask="";
        for(int s=0;s<devDetails.length;s++){
            if(developer.equalsIgnoreCase(devDetails[s])){
                allTask =devDetails[s]+"   "+taskName[s]+"   "+taskStatus[s]+"\n";
            }
        }
         return allTask;
}
     

   public static String deleteTask(String nameOFtask) {//method deletes task details using task name
       
       String[] detailsDev=new String[devDetails.length];
       String[] nameTask=new String[taskName.length];
       String[] idTask=new String[taskId.length];
       int[] dura=new int[duration.length];
           
       String[] taskStat=new String[taskStatus.length];
        
        
        
        int dex2=0;
        int dexx=0;
        for(int s=0;s<taskName.length;s++){
            if(taskName[s].equals(nameOFtask)){
                
                 dexx=s;
            }
            else{
               detailsDev[s]=taskName[s];
               dex2++;
            }
            
        }
        int del=0;
        for(int e=0;e<duration.length;e++){
            if(e!=dexx){
               detailsDev[del]=devDetails[e]; 
               dura[del]=duration[e];
               idTask[del]=taskId[e];
               taskStat[del]=taskStatus[e];
                
                
                
                del++;
                
                
            }
            
        }
        
        duration= dura;
        taskId=idTask;
        taskStatus=taskStat;
        devDetails=detailsDev;
        taskName=nameTask;
        
        return null;
        
      
    }
  
   
   public static String displayReport(){//method shows all details of a developer
       String all = null;
       
       for(int s=0;s<devDetails.length;s++){
           
                 all ="Task Name "+taskName[s]+"\n"+"Developer Name "+devDetails[s]+"\n"+"Task ID "+taskId[s]+"\n"+"Task Duration "+duration[s]+"\n"+"Task Status "+taskStatus[s];
             
   }
        return all ;
}
}