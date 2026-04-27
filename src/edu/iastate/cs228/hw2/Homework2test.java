package edu.iastate.cs228.hw2;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;

import org.junit.jupiter.api.Test;

/**
 * 
 * @author saratheriault
 * 
 * Testing for Homework 2 
 *
 */

public class Homework2test {
	PointScanner[] scanners = new PointScanner[4]; 

	/**
	 * Test 1: Insertion sort MCP
	 * @throws FileNotFoundException 
	 * @throws InputMismatchException 
	 */
    @Test
    void TestInsertionSort() throws InputMismatchException, FileNotFoundException {
    	scanners[0] = new PointScanner("/Users/saratheriault/codelol/homework2/src/edu/iastate/cs228/hw2/test2.txt", Algorithm.InsertionSort);
    	scanners[0].scan();
    	System.out.println("Insertion Sort: " + scanners[0].toString());
		assertEquals("MCP: (8, 7)", scanners[0].toString());
		
    }
    
	/**
	 * Test 2: Merge sort MCP
	 * @throws FileNotFoundException 
	 * @throws InputMismatchException 
	 */
    @Test
    void TestMergeSort() throws InputMismatchException, FileNotFoundException {
    	scanners[1] = new PointScanner("/Users/saratheriault/codelol/homework2/src/edu/iastate/cs228/hw2/test2.txt", Algorithm.MergeSort);
    	scanners[1].scan();
    	System.out.println("Merge Sort: " + scanners[1].toString());
		assertEquals("MCP: (8, 7)", scanners[1].toString());
		
    }
    
	/**
	 * Test 3: Quick sort MCP
	 * @throws FileNotFoundException 
	 * @throws InputMismatchException 
	 */
    @Test
    void TestQuickSort() throws InputMismatchException, FileNotFoundException {
    	scanners[2] = new PointScanner("/Users/saratheriault/codelol/homework2/src/edu/iastate/cs228/hw2/test2.txt", Algorithm.QuickSort);
    	scanners[2].scan();
    	System.out.println("Quick Sort: " + scanners[2].toString());
		assertEquals("MCP: (8, 7)", scanners[2].toString());
		
    }
    
	/**
	 * Test 4: Selection sort MCP
	 * @throws FileNotFoundException 
	 * @throws InputMismatchException 
	 */
    @Test
    void TestSelectionSort() throws InputMismatchException, FileNotFoundException {
    	scanners[3] = new PointScanner("/Users/saratheriault/codelol/homework2/src/edu/iastate/cs228/hw2/test2.txt", Algorithm.SelectionSort);
    	scanners[3].scan();
    	System.out.println("Selection Sort: " + scanners[3].toString());
		assertEquals("MCP: (8, 7)", scanners[3].toString());
		
    }
    
    

}

