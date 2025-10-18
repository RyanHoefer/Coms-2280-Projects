/**
 * @author Ryan Hoefer
 */
package edu.iastate.cs2280.hw2;

/**
 * This class implements the quicksort algorithm for an array of Student objects.
 * It uses a median-of-three pivot selection strategy to improve performance and
 * avoid worst-case scenarios with already sorted or reverse-sorted data.
 */
public class QuickSorter extends AbstractSorter {
	

  protected QuickSorter(Student[] students) throws IllegalArgumentException {
		super(students);
		algorithm = "QuickSort";
	}

  /**
   * Selects a pivot using the median-of-three strategy. It considers the first,
   * middle, and last elements of the subarray, sorts them, and uses the median
   * as the pivot. The pivot is swapped to the last position (last)
   * to simplify the partition step.
   *
   * @param first The starting index of the subarray.
   * @param last  The ending index of the subarray.
   */
  private void medianOfThree(int first, int last) {
	  int middle = (first + last )/2;
	  
	  //sort the first, midddle, and last students
	  if(this.studentComparator.compare(students[first], students[middle]) > 0) {
		  swap(first,middle);
	  }
	  if(this.studentComparator.compare(students[first], students[last]) > 0) {
		  swap(first,last);
	  }
	  if(this.studentComparator.compare(students[middle], students[last]) > 0) {
		  swap(middle,last);
	  }
	  swap(middle, last);
	  
  }

	@Override
	public void sort() {
		if(students != null && students.length > 1) {
			//start sort
			quickSort(0,students.length -1);
		}
		
		
	}
	/**
	 * partitions the array, all elements to the left of the pivot are greater or less than depending on the sorting criteria. same thing for elements to the right of the pivot
	 * @param first starting index of the subarray
	 * @param last last index of the subarray
	 * @return the final pivot position of the pivot index
	 */
	private int partition(int first, int last) {
		
		medianOfThree(first,last);
		
		int pivotIndex = last;
		Student pivot = students[pivotIndex];//stores the value of the pivot
		
		//indicies of the pointers, left will go from left to right and vice versa
		int left = first;
		int right = last - 1;
		
		//continue until the pointers cross
		while (left <= right ) {
			// increment the left pointer until the elemenet doesnt satisfy the criteria
			while (left <= right && this.studentComparator.compare(students[left], pivot) <= 0) {
				left++;
			}
			//increment the right pointer until the element doesnt satisfy the criteria
			while (left <= right && this.studentComparator.compare(students[right], pivot) >= 0) {
				right--;
			}
			//if the pointers didnt cross then swap
			if(left < right) {
				swap(left,right);
			}
		}
		//place the pivot in the final sorted position
		swap(left, pivotIndex);
		
		return left;
	}
	
	private void quickSort(int first, int last) {
		//base case, got to sorted array or is of length 0
		if(first < last) {
			// if the size is greater than 3 do full partition process
			if(last - first >= 2) {
				//partition the array to find the piviots final position
				int pivotIndex = partition(first,last);
				//sort the left part of the array
				quickSort(first , pivotIndex - 1);
				//sort the right part of the array
				quickSort(pivotIndex + 1, last);
				
			}else if(last - first == 1){// if the size has only two elements then partitioning isn't needed
				if(this.studentComparator.compare(students[first], students[last]) > 0) {
					//swap elemets if needed
					swap(first, last);
				}
				
			}
		}
	}
	
}











