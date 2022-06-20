/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author ST10158388
 */
public class TaskIT {
    
    public TaskIT() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of checkTaskDescription method, of class Task.
     */
    @Test
    public void testCheckTaskDescription() {
        System.out.println("checkTaskDescription");
        String taskDescription = "Create Add Task feature to add task users";
        boolean expResult = true;
        boolean result = Task.checkTaskDescription(taskDescription);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
       
    }

    /**
     * Test of createTaskId method, of class Task.
     */
    @Test
    public void testCreateTaskId() {
        System.out.println("createTaskId");
        String taskName = "Add Feature";
        String devDetails = "Robyn";
        int taskNo = 2;
        String expResult = "AD:2:BYN";
        String result = Task.createTaskId(taskName, devDetails, taskNo);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of printTaskDetails method, of class Task.
     */
    @Test
    public void testPrintTaskDetails() {
        System.out.println("printTaskDetails");
        String taskStatus = "Doing";
        String devDetails = "Mike Smith";
        String taskName = "Add Feature";
        int taskNo = 2;
        String taskDescription = "Create Add Task feature to add task users";
        int taskDuration = 10;
        String taskId = "";
        String expResult = "Doing,Mike Smith,2,Add Feature,10hrs,MI:2;ITH";
        String result = Task.printTaskDetails(taskStatus, devDetails, taskName, taskNo, taskDescription, taskDuration, taskId);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of returnTotalHours method, of class Task.
     */
    @Test
    public void testReturnTotalHours() {
        System.out.println("returnTotalHours");
        int taskDuration =10;
        int totalHours = 0;
        int taskNo = 2;
        Integer expResult = 20;
        Integer result = Task.returnTotalHours(taskDuration, totalHours, taskNo);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }
    
}
