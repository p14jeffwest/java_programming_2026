package ch02;

public class P2_Types {
    public static void main(String[] args) {
        // 생산 공정별 처리 시간을 저장하는 배열
        int[] processTimes = { 12, 45, 30, 22 };

        // 배열의 특정 요소에 접근 및 수정
        processTimes[0] = 15;
        System.out.println("첫 번째 공정 시간: " + processTimes[0]);

        // 클래스를 이용한 객체 생성 (참조형 변수 선언)
        Part myPart = new Part();
        myPart.name = "Gear-A";
        myPart.stock = 100;
    }
}

// 부품(Part) 정보를 담는 클래스 정의
class Part {
    String name;
    int stock;
}
