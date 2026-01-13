package com.dsa.binarySearch.DSA_JAVA_PROGRAMS;

public class FloorOfNumber {

	static int floorOfNumber(int[] arr, int target, int middle) {

		if (arr.length == 0) {
			return -1;
		}
		if (target <= arr[middle]) {

			for (int i = middle; i > 0; i--) {

				if (arr[i] <= target) {
					return arr[i];
				}

			}

		} else {

			for (int i = arr.length-1; i > middle; i--) {

				if (arr[i] <= target) {
					return arr[i];
				}
			}

		}

		return -1;

	}

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 5, 7, 8, 10 };

		int start = 0;
		int end = arr.length;

		int middle = start + (end - start) / 2;

		System.out.println(middle);

		int target = 2;

		// array of largest element which is smaller equal to and smaller than
		int result = floorOfNumber(arr, target, middle);
		
		System.out.println(result);

	}

}
