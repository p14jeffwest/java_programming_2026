package ch03;

public class DataSummation {
    public static void main(String[] args) {
        // 5개의 시점(Time Step)에 대한 센서 관측값
        double[] sensorData = { 10.5, 12.1, 11.8, 13.2, 12.5 };
        double sum = 0.0;

        // 향상된 for 구문
        for (double d : sensorData) {
            sum += d;
            // 각 시점까지의 누적값 출력 (디버깅용)
            System.out.println("데이터 누적 중: " + sum);
        }

        double average = sum / sensorData.length;
        System.out.println("전체 구간 평균값: " + average);
    }
}
