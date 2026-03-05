package ch03;

import java.util.Scanner;

public class MenuExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- 간단한 메뉴 ---");
            System.out.println("1. 설비 상태 확인");
            System.out.println("2. 데이터 로깅 시작");
            System.out.println("0. 프로그램 종료");
            System.out.print("선택: ");

            choice = scanner.nextInt(); // 사용자 입력 받기

            switch (choice) {
                case 1:
                    System.out.println("-> 설비 상태를 확인합니다.");
                    break;
                case 2:
                    System.out.println("-> 데이터 로깅을 시작합니다.");
                    break;
                case 0:
                    System.out.println("-> 프로그램을 종료합니다.");
                    break;
                default:
                    System.out.println("-> 잘못된 선택입니다. 다시 시도하세요.");
            }
        } while (choice != 0); // 사용자가 0을 입력할 때까지 반복

        scanner.close();
    }
}