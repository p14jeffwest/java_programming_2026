package ch04;

import java.util.Arrays; // Arrays 클래스 사용을 위해 import 필요

public class ArrayComparison {
    public static void main(String[] args) {
        int[] a = { 10, 20, 30 };
        int[] b = { 10, 20, 30 };
        int[] c = { 10, 20, 40 };

        // 1. 단순 비교 연산자 (==) 사용: false 출력 (내용물은 같지만, 메모리 주소가 다른 별개의 객체임)
        System.out.println("a == b (주소 비교): " + (a == b));

        // 2. Arrays.equals() 사용: true 출력 (길이와 모든 요소의 값이 같음)
        System.out.println("Arrays.equals(a, b) (값 비교): " + Arrays.equals(a, b));

        // false 출력 (마지막 요소의 값이 다름)
        System.out.println("Arrays.equals(a, c) (값 비교): " + Arrays.equals(a, c));
    }
}
