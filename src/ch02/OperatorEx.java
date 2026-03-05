package ch02;

public class OperatorEx {
    public static void main(String[] args) {
        // --- 입력 데이터 (Raw Data) ---
        int impression = 1000; // 노출수 (광고가 고객에게 보여진 횟수)
        int click = 53; // 클릭수
        int conversion = 3; // 구매 전환수 (실제 구매 건수)

        // --- 1. 산술 연산 (지표 계산) ---
        // CTR(클릭률) = 클릭수 / 노출수 * 100
        // 주의: 정수 나누기 정수는 정수가 되므로, 하나를 double로 변환해야 함
        double ctr = ((double) click / impression) * 100;

        // A/B 테스트 그룹 배정 (홀수ID: A그룹, 짝수ID: B그룹)
        int logicId = 1024; // 임의의 광고 ID
        int groupCode = logicId % 2; // 나머지가 0 또는 1

        System.out.println("== 성과 지표 ==");
        System.out.println("CTR (클릭률): " + ctr + "%");
        System.out.println("A/B 그룹코드: " + groupCode);

        // --- 2. 비교 및 논리 연산 (데이터 필터링) ---
        // 우수 광고 기준: CTR이 5.0% 이상이고(AND), 구매 전환이 1건 이상 발생해야 함
        boolean isHighCtr = ctr >= 5.0;
        boolean hasConversion = conversion > 0;

        // 최종 선정 여부
        boolean isSelected = isHighCtr && hasConversion;

        System.out.println("== 우수 광고 선정 ==");
        System.out.println("CTR 5% 이상? " + isHighCtr);
        System.out.println("구매 발생? " + hasConversion);
        System.out.println("최종 선정 여부: " + isSelected);

        // --- 3. 증감 연산 (데이터 카운팅) ---
        // 분석이 끝난 후 처리된 데이터 건수 증가
        int processedCount = 0;
        processedCount++; // 처리 건수 1 증가

        System.out.println("처리된 데이터: " + processedCount + "건");
    }
}
