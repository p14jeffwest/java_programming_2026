package ch03;

public class OptimizationLoop {
    public static void main(String[] args) {
        double cruErr = 10.0; // 오차
        double rate = 0.5; // 학습률 (오차 감소 비율)
        int i = 0; // 반복 횟수

        // 오차가 0.1보다 큰 동안 계속 반복
        while (cruErr > 0.1) {
            i++;
            cruErr *= rate; // 오차가 점점 줄어든다고 가정
            System.out.println("Epoch " + i + ": 현재 오차 = " + cruErr);
        }

        System.out.println("최적화 완료. 총 반복 횟수: " + i);
    }
}
