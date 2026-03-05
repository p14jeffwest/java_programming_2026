package ch02;

public class VarEx1 {
    public static void main(String[] args) {
        // 1. 변수 선언과 동시에 초기화
        int year = 2026;
        int production = 500;

        // 2. 변수 값 출력
        System.out.println("Year: " + year);
        System.out.println("Production: " + production);

        // 3. 변수 값 변경 (재할당)
        production = 600;
        System.out.println("Updated Production: " + production);
    }
}
