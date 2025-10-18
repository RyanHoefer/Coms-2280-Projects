/**
 * @author Ryan Hoefer
 */
package edu.iastate.cs2280.hw2;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

/**
 * This class serves as the main driver for the sorting algorithm comparison application.
 * It provides a prompt interface for users to generate or load student data,
 * run four different sorting algorithms (Selection, Insertion, Merge, Quick),
 * and compare their performance based on execution time. The results can be
 * displayed in the console and optionally exported to a CSV file.
 */
public class CompareSorters {

  /**
   * The main entry point of the application. It presents a menu to the user to
   * choose between generating random student data, reading data from a file, or exiting.
   * For each set of data, it runs the sorting algorithms and prints their performance statistics.
   * Should handle InputMismatchExceptions and FileNotFoundExceptions gracefully.
   *
   * @param args Command-line arguments (not used).
   */
  public static void main(String[] args) {
	  int trialNum = 0;
	  int usrChoice = -1;
	  Student[] stuArr = null;
	
	  System.out.println("Sorting Algorithms Performance Analysis using Student Data\n");
	  System.out.println("keys:  1 (random student data)  2 (file input)  3 (exit)");
    
    
	  Scanner scan = new Scanner(System.in);
	  //while loop for main i/o loop. ends when user chooses 3
	  while (true) {
		  trialNum++;
    	System.out.print("Trial " + trialNum + ": ");
    	usrChoice = scan.nextInt();
    	scan.nextLine();//consume new line
    	
    	try {
	    	if(usrChoice == 1) {
	    		stuArr = randomStudentData(scan);
		  		
	    	}else if(usrChoice == 2) {
	    		System.out.print("File name: ");
		  		String fileName = scan.next().trim();
	    		stuArr = getArrFromFile(fileName);
	    		
	    	}else if(usrChoice == 3) {
	    		System.out.println("Exiting program.");
	    		break;
	    		
	    	}else {
	    		System.out.println("Invalid choice. please enter 1, 2, or 3.");
	    		continue;//executes loop again
	    	}
	    	StudentScanner selectionScanner = new StudentScanner(stuArr,Algorithm.SelectionSort);
	    	StudentScanner insertionScanner = new StudentScanner(stuArr,Algorithm.InsertionSort);
	    	StudentScanner mergeScanner = new StudentScanner(stuArr,Algorithm.MergeSort);
	    	StudentScanner quickScanner = new StudentScanner(stuArr,Algorithm.QuickSort);
	    	
	    	mergeScanner.scan();
	    	insertionScanner.scan();
	    	quickScanner.scan();
	    	selectionScanner.scan();
	    	
	    	Student medianStudent = insertionScanner.getMedianStudent();
	    	int size = stuArr.length;
	    	
	    	System.out.println("algorithm       size   time (ns)");
	    	System.out.println("------------------------------------");
	    	System.out.println("SelectionSort   " + size +  "   " + selectionScanner.scanTime);
	    	System.out.println("InsertionSort   " + size +  "   " + insertionScanner.scanTime);
	    	System.out.println("MergeSort       " + size +  "   " + mergeScanner.scanTime);
	    	System.out.println("QuickSort       " + size +  "   " + quickScanner.scanTime);
	    	System.out.println("------------------------------------");
	    	System.out.println("");
	    	System.out.printf("Median Student Profile: (GPA: %.2f, Credits: %d)", medianStudent.getGpa(),medianStudent.getCreditsTaken());
	    	System.out.println("");
	    	
	    	
	    	
    	while(true) {
    		System.out.println("Export results to CSV? (y/n): ");
    		String exportChoice = scan.next();
    		
    		if(exportChoice.toLowerCase().equals("y")) {
    			
    			System.out.println("Enter filename for export (e.g., results.csv): ");
    			StudentScanner[] scannerArr = new StudentScanner[4];
    			scannerArr[0] = selectionScanner;
    			scannerArr[1] = insertionScanner;
    			scannerArr[2] = mergeScanner;
    			scannerArr[3] = quickScanner;
    			handleExportOption(scan, scannerArr);
    	    	break;
    		
    		}else if(exportChoice.toLowerCase().equals("n")) {
    			break;
    		}else {
    			System.out.println("Invalid input, please enter y or n");
    		}
    	}
    	
    	
 
    	}catch(InputMismatchException e) {
    		System.out.print("Invalid input try again");
    		continue;
    	}
    	catch(Exception e) {
    		continue;
    	}
    	
    	
    }
    scan.close();
  }
  /**
   * given a scanner, will prompt the user to enter a number of random students to generate and then returns an array of students
   * @param scan scanner from main method
   * @return students Random array of students
   * @throws InputMismatchException if user enters an invalid number
   * @throws Exception if user enters a number less than 1
   */
  private static Student[] randomStudentData(Scanner scan) throws InputMismatchException,Exception{
  		try {
  		System.out.println("Enter number of random students: ");
  		int stuNum = scan.nextInt();
  		scan.nextLine();// consume new line
  		
  		if(stuNum < 1) {
  			System.out.println("Number of students must be at least 1.");
  			throw new Exception();
  			
  		}
	  		Student[] students = new Student[stuNum]; 
	  		Random rand = new Random();
	  		students = generateRandomStudents(stuNum, rand);
	  		
	  		return students;
	  		
  		}catch(InputMismatchException e) {
  			System.out.println("Invalid number. Please enter an integer.");
  			throw e;
  			
  		}
  		
  	
	 
  }
  /**
   * gets an Arr of students that is given by the file
   * @param fileName path to file
   * @return students Array of students corresponding to the file path given
   * @throws InputMismatchException 
   * @throws Exception
   */
  public static Student[] getArrFromFile(String fileName) throws InputMismatchException,Exception{
  		
	  		Student[] students;
	  		students = readStudentsFromFile(fileName);
	  		return students;
	  	
  		
  }
	 
  
  
  
  /**
   * Handles the user prompt for exporting sorting performance results to a CSV file.
   * This method catches and handles a {@link FileNotFoundException} if the specified
   * output file cannot be created or written to, printing an error message to the console.
   *
   * @param scan     The Scanner object to read user input.
   * @param scanners An array of StudentScanner objects containing the performance stats.
 * @throws FileNotFoundException 
   */
  private static void handleExportOption(Scanner scan, StudentScanner[] scanners) {
	  String fileName = scan.next();
	  
	  try {
		PrintWriter printWriter = new PrintWriter(fileName);
		printWriter.println("Algorithm, Size, Time(ns)");
		
		for(StudentScanner scanner : scanners) {
			if(scanner != null) {
				printWriter.println(scanner.stats());
			}
		}
		 System.out.println("Data exported successfully to " + fileName);
		 printWriter.close();
	} catch (FileNotFoundException e) {
		System.out.println("File Not Found.");
		return;
	}
	
	  
	  
	  
  }

  /**
   * Generates an array of Student objects with random GPA and credit values.
   *
   * @param numStudents The number of random students to generate.
   * @param rand        The Random object to use for generating values.
   * @return An array of randomly generated Student objects.
   * @throws IllegalArgumentException if numStudents is less than 1.
   */
  public static Student[] generateRandomStudents(int numStudents, Random rand) {
	  if(numStudents < 1) {
		  throw new IllegalArgumentException();
	  }
	  
	  Student[] stuArr = new Student[numStudents];
	  Student student;
	  double gpa;
	  int credits;
	  
	  for (int i = 0; i < numStudents; i ++) {
		  gpa = rand.nextDouble() * 4.0;//gpa between 4.00 and 0
		  credits = rand.nextInt(150) + 1;//gpa between 150 and 0
		  student = new Student(gpa, credits);
		  stuArr[i] = student;
	  }
	  
	  return stuArr;
  }

  /**
   * Reads student data from a text file. Each line of the file should contain a
   * GPA (double) followed by credits taken (int), separated by whitespace.
   *
   * @param filename The name of the file to read from.
   * @return An array of Student objects created from the file data.
   * @throws FileNotFoundException    if the specified file does not exist.
   * @throws InputMismatchException   if the file content is not in the expected format
   * (e.g., non-numeric data, empty file).
   */
  private static Student[] readStudentsFromFile(String filename) throws FileNotFoundException, InputMismatchException {
	  try {
		  
		  File file = new File(filename);
		  Scanner scan = new Scanner(file);
		  ArrayList<Student> stuList = new ArrayList<Student>();
		  
		  Student student;
		  double gpa; 
		  int creditNum;
		  
		  // runs untill file has more lines to read
		  while (scan.hasNext()) {
			  try {
				  //first value will be gpa
				if (!scan.hasNextDouble()) {
					System.out.println("Error: Input file format is incorrect. File format error: Invalid GPA format. Expected a double.");
					scan.close();
					throw new InputMismatchException();
				  }
				
				  gpa = scan.nextDouble();
				  //second value will be cerdit number
				  if (!scan.hasNextInt()) {
						System.out.println("Error: Input file format is incorrect. File format error:Invalid credits format. Expected an integer.");
						scan.close();
						throw new InputMismatchException();
					  }	
				  
				  creditNum = scan.nextInt();
				  student = new Student(gpa,creditNum);
				  stuList.add(student);
				  
			  }catch(InputMismatchException e) {
				  scan.close();
				  throw e;
			  }
			
		  }
		  
		  scan.close();
		  
		  if (stuList.size() == 0) {
			  System.out.println("Error: Input file format is incorrect. File is empty or contains no valid student data.");
			  throw new InputMismatchException();
			  
		  }
		  
		  return stuList.toArray(new Student[0]);
	  }catch(FileNotFoundException e) {
		  System.out.println("Error: File not found: " + filename);
		  throw e;
	  }
  }
}
