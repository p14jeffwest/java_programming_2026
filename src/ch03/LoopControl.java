package ch03;

public class LoopControl {
    public static void main(String[] args) {
        int[] rawData = { 10, 20, -1, 30, -1, 40, -999, 50 };

        for (int data : rawData) {
            if (data == -999) {
                System.out.println("치명적 오류 데이터 발견. 분석을 중단합니다.");
                break; // 반복문 탈출
            }

            if (data == -1) {
                System.out.println("결측치 발견. 건너뜁니다.");
                continue; // 아래 코드를 실행하지 않고 다음 데이터로 넘어감
            }

            System.out.println("정상 데이터 처리: " + data);
        }

    }
}
