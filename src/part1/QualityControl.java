package part1;

public class QualityControl {
    public static void main(String[] args) {
        // --- 1. 데이터 수집 (Raw Data) ---
        // 3개의 라인에 대한 데이터를 배열로 관리
        String[] lineNames = { "Line-A", "Line-B", "Line-C" };
        int[] productionCounts = { 5000, 4500, 4800 }; // 생산량
        int[] defectCounts = { 120, 150, 45 }; // 불량품 수

        // 전체 공장 집계를 위한 변수
        int totalProduction = 0;
        int totalDefects = 0;

        System.out.println("=== 일일 품질 관리 리포트 ===");
        System.out.println("관리 기준: 불량률 3.0% 미만 '양호', 이상 '점검'");
        System.out.println("-------------------------------------------");

        // --- 2. 라인별 분석 (반복문 & 조건문) ---
        for (int i = 0; i < lineNames.length; i++) {
            // 2-1. 불량률 계산
            // 주의: 정수끼리의 나눗셈은 0이 되므로, (double)로 캐스팅 필수!
            double defectRate = (double) defectCounts[i] / productionCounts[i] * 100;

            // 2-2. 품질 판정 (QC Decision)
            String grade = "양호";
            if (defectRate >= 3.0) {
                grade = "점검";
            }

            // 2-3. 전체 집계 누적
            totalProduction += productionCounts[i];
            totalDefects += defectCounts[i];

            // 2-4. 개별 라인 리포트 출력
            // String.format("%.2f")를 사용하여 소수점 둘째 자리까지 깔끔하게 출력
            System.out.println(lineNames[i] + " >> "
                    + "생산: " + productionCounts[i] + "개, "
                    + "불량: " + defectCounts[i] + "개 "
                    + "(" + String.format("%.2f", defectRate) + "%) "
                    + "-> [" + grade + "]");
        }

        System.out.println("-------------------------------------------");

        // --- 3. 최종 요약 (전체 통계) ---
        double totalDefectRate = (double) totalDefects / totalProduction * 100;

        System.out.println("[Total Report]");
        System.out.println("총 생산량: " + totalProduction + "개");
        System.out.println("총 불량품: " + totalDefects + "개");
        System.out.println("평균 불량률: " + String.format("%.2f", totalDefectRate) + "%");
    }
}
