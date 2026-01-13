package com.dsa.binarySearch.DSA_JAVA_PROGRAMS;

public class CeilOfNumber {

	static int ceil_of_Number(int[] arr, int target, int middle) {

		if (arr.length == 0) {
			return -1;
		}
		if (target > arr[middle]) {
			System.out.println("Target greater");

			for (int i = middle; i < arr.length; i++) {

				if (arr[i] >= target) {
					return arr[i];
				}

			}

		} else {
			System.out.println("Target smaller");
			for(int i=0;i<=middle;i++) {
				
				if (arr[i] >= target) {
					return arr[i];
				}
				
			}
		}
		return -1;

	}

	public static void main(String[] args) {

		int[] arr = { 2, 3, 5, 9, 14, 16, 18 };
		int target = 20;

		int middle = arr.length / 2;

		/* Ceiling means the smallest array number which is equal or greater. */
		int result = ceil_of_Number(arr, target, middle);
		System.out.println(result);

	}

}
