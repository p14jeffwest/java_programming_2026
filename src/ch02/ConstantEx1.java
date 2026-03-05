// package ch02;

public class ConstantEx1 {
    public static void main(String[] args) {
        // 1. 상수 선언과 동시에 초기화
        final double PI = 3.14159;
        final int MAX_LOGIN_ATTEMPTS = 5;

        // 2. 상수 사용
        double radius = 10.0;
        double area = radius * radius * PI; // 원의 넓이 계산

        System.out.println("원의 반지름: " + radius);
        System.out.println("원주율(PI): " + PI);
        System.out.println("원의 넓이: " + area);
        System.out.println("최대 로그인 시도 횟수: " + MAX_LOGIN_ATTEMPTS);

        // 3. 상수 값 변경 시도 (주석 해제 후 컴파일 해보기)
        // PI = 3.14; // 컴파일 오류 발생 코드
    }
}
