package com.akashjava;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LinearSearch {
    public static int[] searchIndices(int[] arr, int target) {
        List<Integer> indices = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                indices.add(i);
            }
        }

        return indices.isEmpty() ? new int[]{0} : indices.stream().mapToInt(i -> i).toArray();
    }

    public static void main(String[] args) {
        int[] array = {1, 2, 1, 1, 4};
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the element to search: ");
        int searchElement = scanner.nextInt();

        int[] result = searchIndices(array, searchElement);

        System.out.print("Indices: ");
        for (int index : result) {
            System.out.print(index + " ");
        }

        scanner.close();
    }
}
