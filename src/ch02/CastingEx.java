package ch02;

public class CastingEx {
    public static void main(String[] args) {
        // 1. 자동 형 변환 (작은 거 -> 큰 거)
        int iValue = 10;
        double dValue = iValue; // int가 double로 자동 변환
        System.out.println("자동 변환(int -> double): " + dValue);

        // 2. 강제 형 변환 (큰 거 -> 작은 거)
        double sensorData = 85.9;
        int displayData = (int) sensorData; // 소수점 버림 발생
        System.out.println("강제 변환(double -> int): " + displayData);

        // 3. 연산 시의 형 변환 (주의할 점!)
        int totalScore = 95;
        int subjectCount = 2;

        // 정수 나누기 정수는 '몫'만 남음 (95 / 2 = 47)
        double avg1 = totalScore / subjectCount;

        // 하나를 double로 강제 변환해야 정확한 실수가 나옴 (95.0 / 2 = 47.5)
        double avg2 = (double) totalScore / subjectCount;

        System.out.println("잘못된 평균 계산: " + avg1);
        System.out.println("정확한 평균 계산: " + avg2);
    }
}
