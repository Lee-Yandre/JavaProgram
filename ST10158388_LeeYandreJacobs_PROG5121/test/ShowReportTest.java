/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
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
public class ShowReportTest {
    
    public ShowReportTest() {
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
     * Test of statusOfDone method, of class ShowReport.
     */
    @Test
    public void testStatusOfDone() {
        System.out.println("statusOfDone");
        String expResult = "Mike Smith";
        String result = ShowReport.statusOfDone();
        assertEquals("Mike Smith", result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of longestDuration method, of class ShowReport.
     */
    @Test
    public void testLongestDuration() {
        System.out.println("longestDuration");
        String expResult = "Glenda Oberhoizer,11";
        String result = ShowReport.longestDuration();
        assertEquals("Glenda Oberhoizer,11", result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchTaskName method, of class ShowReport.
     */
    @Test
    public void testSearchTaskName() {
        System.out.println("searchTaskName");
        String nameOFtask = "Create Login";
        String expResult = "Mike Smith,Create Login";
        String result = ShowReport.searchTaskName(nameOFtask);
        assertEquals("Mike Smith,Create Login", result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchTaskStatus method, of class ShowReport.
     */
    @Test
    public void testSearchTaskStatus() {
        System.out.println("searchTaskStatus");
        String developer = "Samantha Paulson";
        String expResult = "Create Reports";
        String result = ShowReport.searchTaskStatus(developer);
        assertEquals("Create Reports", result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of deleteTask method, of class ShowReport.
     */
    @Test
    public void testDeleteTask() {
        System.out.println("deleteTask");
        String nameOFtask = "Create Reports";
        String expResult = "Entry create reports successfully deleted";
        String result = ShowReport.deleteTask(nameOFtask);
        assertEquals("Entry create reports successfully deleted", result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayReport method, of class ShowReport.
     */
    @Test
    public void testDisplayReport() {
        System.out.println("displayReport");
        String expResult = "";
        String result = ShowReport.displayReport();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
