/**
 * @author Ryan Hoefer
 */
package edu.iastate.cs2280.hw2;

public class InsertionSorter extends AbstractSorter{

	protected InsertionSorter(Student[] students) throws IllegalArgumentException {
		super(students);
		this.algorithm = "InsertionSort";
	}
	/**
	 * uses insertion sort to sort the student array by the given comparator
	 */
	@Override
	public void sort() {
		
		for(int i = 1; i < this.students.length; i++) {
			Student key = students[i];
			int j = i-1;
			while(j>=0 && this.studentComparator.compare(students[j], key) > 0 ) {
				students[j+1] = students[j];
				j--;
			}
			students[j+1] = key;
		}
		
	}

}
