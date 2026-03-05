package ch03;

import java.util.Arrays;

public class MatrixComparison {
    public static void main(String[] args) {
        // 2차원 배열(행렬) 생성 및 초기화
        int[][] grid1 = {
                { 255, 0, 0 },
                { 0, 255, 0 },
                { 0, 0, 255 }
        };
        int[][] grid2 = {
                { 255, 0, 0 },
                { 0, 255, 0 },
                { 0, 0, 255 }
        };

        // 1. Arrays.equals() 사용 시 실패
        // false 출력 (내부 1차원 배열 객체들의 주소가 다르기 때문)
        System.out.println("Arrays.equals(grid1, grid2): " + Arrays.equals(grid1, grid2));

        // 2. Arrays.deepEquals() 사용 시 성공
        // true 출력 (깊은 단계까지 내려가서 모든 요소 값을 비교함)
        System.out.println("Arrays.deepEquals(grid1, grid2): " + Arrays.deepEquals(grid1, grid2));
    }
}
