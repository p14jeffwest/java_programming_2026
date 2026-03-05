package ch03;

import java.util.Arrays;

public class SortAndCompare {
    public static void main(String[] args) {
        int[] arr1 = { 30, 10, 20 };
        int[] arr2 = { 10, 20, 30 };

        // 1. 정렬 전 비교
        // false 출력 (순서가 달라 다르게 인식함)
        System.out.println("정렬 전 비교: " + Arrays.equals(arr1, arr2));

        // 2. 정렬 수행
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // 3. 정렬 후 비교
        // true 출력 (요소의 구성 값이 같아짐)
        System.out.println("정렬 후 비교: " + Arrays.equals(arr1, arr2));
    }
}
