package ch02;

public class DataTypeEx {
    public static void main(String[] args) {
        // 1. 논리형 (QC 합격 여부)
        boolean isPassed = true;

        // 2. 문자형 (공정 등급) - 문자는 작은따옴표(') 사용
        char grade = 'A';

        // 3. 정수형 (일일 생산량)
        int dailyProduction = 15000;

        // 4. 정수형 (연간 누적 생산량 - 값이 큼)
        // long 타입은 숫자 뒤에 'L'을 붙여야 함 (안 붙이면 int로 인식해 에러 발생 가능)
        long yearlyProduction = 3000000000L;

        // 5. 실수형 (제품 무게) - 실수는 기본이 double
        double weight = 75.45;

        // 6. 실수형 (정밀도가 낮은 경우)
        // float 타입은 숫자 뒤에 'f'를 붙여야 함 (안 붙이면 double로 인식해 에러 발생)
        float temperature = 36.5f;

        // 7. 참조형 (부품명) - 문자열은 큰따옴표(") 사용
        String partName = "High-Speed Motor";

        // 결과 출력
        System.out.println("Part Name: " + partName);
        System.out.println("QC Passed: " + isPassed);
        System.out.println("Grade: " + grade);
        System.out.println("Daily Output: " + dailyProduction);
        System.out.println("Yearly Output: " + yearlyProduction);
        System.out.println("Weight: " + weight + "kg");
        System.out.println("Temperature: " + temperature + "°C");
    }
}
