package javaSearchDelet;

public class Main {
	public static void main(String[] args) {
		long[] arr = new long[10];

		arr[0] = 12;
		arr[1] = 44;
		arr[2] = 33;
		arr[3] = 66;
		arr[4] = 77;

		// Number of elements currently used in the array
		int length = 5;

		// Print the original array
		for (int i = 0; i < length; i++) {
		    System.out.println("array[" + i + "] = " + arr[i]);
		}

		// Search algorithm
		int searchVal = 66;
		for (int i = 0; i < length; i++) {
		    if (searchVal == arr[i]) {
		        System.out.println("Found: " + arr[i]);
		        break;
		    }
		}

		// Delete algorithm
		int deleteVal = 33;
		int j;

		// Find the index of the value to delete
		for (j = 0; j < length; j++) {
		    if (arr[j] == deleteVal) {
		        break;
		    }
		}

		// If the value was found, shift elements to the left
		if (j < length) {
		    for (int k = j; k < length - 1; k++) {
		        arr[k] = arr[k + 1];
		    }
		    length--;
		}

		// Print the array after deletion
		for (int i = 0; i < length; i++) {
		    System.out.println("The new array after deletion: " + arr[i]);
		}
	}
}
