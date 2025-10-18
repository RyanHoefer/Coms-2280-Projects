package edu.iastate.cs2280.hw2;

import static org.junit.jupiter.api.Assertions.*;

import java.util.InputMismatchException;

import org.junit.jupiter.api.Test;

class InsertionSorterTest {

	@Test
	void testStudents() throws InputMismatchException, Exception {
		Student expectedMedianStudent = new Student(2.50,73);
		
		Student[] stuArr = CompareSorters.getArrFromFile("students.txt");
		StudentScanner insertionScanner = new StudentScanner(stuArr,Algorithm.InsertionSort);
		insertionScanner.scan();
		Student actualMedianStudent = insertionScanner.getMedianStudent();
		assertEquals(expectedMedianStudent , actualMedianStudent);
		
	}
	@Test
	void testSortedMedian() throws InputMismatchException, Exception {
		Student expectedMedianStudent = new Student(2.4,6);
		
		Student[] stuArr = CompareSorters.getArrFromFile("sorted.txt");
		StudentScanner insertionScanner = new StudentScanner(stuArr,Algorithm.InsertionSort);
		insertionScanner.scan();
		Student actualMedianStudent = insertionScanner.getMedianStudent();
		assertEquals(expectedMedianStudent , actualMedianStudent);
		
	}
	@Test
	void testReverseSortedMedian() throws InputMismatchException, Exception {
		Student expectedMedianStudent = new Student(2.4,6);
		
		Student[] stuArr = CompareSorters.getArrFromFile("reverseSorted.txt");
		StudentScanner insertionScanner = new StudentScanner(stuArr,Algorithm.InsertionSort);
		insertionScanner.scan();
		Student actualMedianStudent = insertionScanner.getMedianStudent();
		assertEquals(expectedMedianStudent , actualMedianStudent);
		
	}
	@Test
	void testReverseSortedArrbyGPA() throws InputMismatchException, Exception {
		
		    Student[] expectedArr = {
		    	new Student(3.5, 8),
			    new Student(3.4, 7),
			    new Student(2.4, 6),
			    new Student(2.0, 5),
			    new Student(1.0, 4),
		    };
		    
		Student[] stuArr = CompareSorters.getArrFromFile("reverseSorted.txt");
		InsertionSorter sorter = new InsertionSorter(stuArr);
		sorter.setComparator(0);
		sorter.sort();
		Student[] actualArr = sorter.students;
		assertArrayEquals(expectedArr, actualArr);
		
	}
	@Test
	void testSortedArrbyGPA() throws InputMismatchException, Exception {
		
		    Student[] expectedArr = {
		    	new Student(3.5, 8),
		    	new Student(3.4, 7),
		    	new Student(2.4, 6),
		    	new Student(2.0, 5),
		    	new Student(1.0, 4),
		    };
		
		Student[] stuArr = CompareSorters.getArrFromFile("sorted.txt");
		InsertionSorter sorter = new InsertionSorter(stuArr);
		sorter.setComparator(0);
		sorter.sort();
		Student[] actualArr = sorter.students;
		assertArrayEquals(expectedArr, actualArr);
		
	}
	@Test
	void testReverseSortedArrbyCredits() throws InputMismatchException, Exception {
		
		    Student[] expectedArr = {
		    	new Student(1.0, 4),
		    	new Student(2.0, 5),
		    	new Student(2.4, 6),
		    	new Student(3.4, 7),
		    	new Student(3.5, 8),
		    };
		    
		Student[] stuArr = CompareSorters.getArrFromFile("reverseSorted.txt");
		InsertionSorter sorter = new InsertionSorter(stuArr);
		sorter.setComparator(1);
		sorter.sort();
		Student[] actualArr = sorter.students;
		assertArrayEquals(expectedArr, actualArr);
		
	}
	@Test
	void testSortedArrByCredits() throws InputMismatchException, Exception {
		
		    Student[] expectedArr = {
		    	new Student(1.0, 4),
		    	new Student(2.0, 5),
		    	new Student(2.4, 6),
		    	new Student(3.4, 7),
		    	new Student(3.5, 8),
		    };
		
		Student[] stuArr = CompareSorters.getArrFromFile("sorted.txt");
		InsertionSorter sorter = new InsertionSorter(stuArr);
		sorter.setComparator(1);
		sorter.sort();
		Student[] actualArr = sorter.students;
		assertArrayEquals(expectedArr, actualArr);
		
	}
	@Test
	void testEmpty() throws InputMismatchException {
		assertThrows(InputMismatchException.class, () -> {
	       CompareSorters.getArrFromFile("empty.txt");
	    });
	}
	@Test
	void testError() throws InputMismatchException, Exception {
		assertThrows(InputMismatchException.class, () -> {
		       CompareSorters.getArrFromFile("error.txt");
		    });
	}
	@Test
	void testPerf() throws InputMismatchException, Exception {
		assertThrows(InputMismatchException.class, () -> {
		       CompareSorters.getArrFromFile("perf.csv");
		    });
	}

}
