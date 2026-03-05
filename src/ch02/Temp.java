package ch02;

public class Temp {
    public static void main(String[] args) {

        double[] volts = { 3.3, 5.0, 3.2, 4.9, 3.1 }; // 5개의 데이터를 'volts'라는 하나의 이름으로 묶음

        double sum = 0;
        // 반복문을 이용해 1,000개든 10,000개든 단 몇 줄로 처리가 가능하다.
        for (int i = 0; i < volts.length; i++) {
            sum += volts[i];
        }

        int[] customerIds = new int[1000];

        for (int i = 0; i < customerIds.length; i++) {
            customerIds[i] = i + 1; // 1번부터 1000번까지 ID 부여
        }

    }
}

int maxSpeed = 100; // [변수] 언제든지 값을 바꿀 수 있음
maxSpeed=150; // OK

final int MAX_SPEED = 100; // [상수] final 키워드로 고정
// MAX_SPEED = 150; // 컴파일 오류 발생! 상수의 값은 변경 불가능
