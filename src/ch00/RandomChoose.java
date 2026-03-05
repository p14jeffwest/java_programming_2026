package ch00;

import java.util.Random;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * 학생을 나타내는 클래스
 */
class Student {
    private String name;
    private int id;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }
}

/**
 * 학생 명단을 관리하는 클래스
 * 주로, csv 파일을 읽어서 Student 객체를 생성하고, ArrayList에 저장하는 역할을 수행
 */
class StudentList {
    /**
     * 학생 명단을 csv 파일에서 읽어서 ArrayList<Student>로 반환하는 static 메서드
     */
    public static ArrayList<Student> loadStudentsFromCSV(String csvFilePath) {
        ArrayList<Student> students = new ArrayList<>();

        // 1. csvFilePath를 읽는다.
        // csv 파일 구조: <학생이름>,<학생ID>
        // 예시: 박희진,123456
        try (BufferedReader reader = new BufferedReader(new FileReader(csvFilePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                // 2. 각 줄을 파싱하여 Student 객체를 생성한다.
                String[] parts = line.split(",");
                if (parts.length < 2) {
                    continue;
                }

                String name = parts[0].trim();
                String idText = parts[1].trim();

                try {
                    int id = Integer.parseInt(idText);
                    Student student = new Student(name, id);

                    // 3. 생성된 Student 객체를 ArrayList<Student>에 추가한다.
                    students.add(student);
                } catch (NumberFormatException e) {
                    // 학생 ID가 숫자가 아닌 경우 해당 줄 건너뜀
                }
            }
        } catch (IOException e) {
            System.out.println("CSV 파일 읽기 오류: " + e.getMessage());
        }

        // 4. 완성된 ArrayList<Student>를 반환한다.
        return students;
    }
}

/**
 * 랜덤으로 학생을 선택하는 프로그램
 */
public class RandomChoose {
    public static final String CSV_FILE_PATH_1 = "src/ch00/오전_student_list.csv";
    public static final String CSV_FILE_PATH_2 = "src/ch00/오후_student_list.csv";

    private static int readClassChoice(Scanner scanner) {
        while (true) {
            System.out.print("클래스 선택(1:오전반, 2:오후반) [기본값:1] : ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                return 1;
            }

            if (input.equals("1") || input.equals("2")) {
                return Integer.parseInt(input);
            }
            System.out.println("숫자 1 또는 2를 입력하세요.");
        }
    }

    private static int readRequestedCount(Scanner scanner) {
        while (true) {
            System.out.print("뽑을 인원 수 [기본값:5] : ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                return 5;
            }

            try {
                int requestedCount = Integer.parseInt(input);
                if (requestedCount > 0) {
                    return requestedCount;
                }
                System.out.println("1 이상의 정수를 입력하세요.");
            } catch (NumberFormatException e) {
                System.out.println("1 이상의 정수를 입력하세요.");
            }
        }
    }

    /**
     * 랜덤으로 학생을 선택하는 프로그램
     * 학생 명단을 ArrayList로 관리하고, Random 클래스를 사용하여 랜덤 인덱스를 생성하여 학생을 선택하는 방식으로 구현할 수
     * 있습니다.
     * 
     * @param args
     */

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int classChoice = readClassChoice(scanner);
        int requestedCount = readRequestedCount(scanner);

        String csvFilePath = (classChoice == 1) ? CSV_FILE_PATH_1 : CSV_FILE_PATH_2;
        ArrayList<Student> students = StudentList.loadStudentsFromCSV(csvFilePath);

        if (students.isEmpty()) {
            System.out.println("학생 명단이 비어 있거나 CSV를 읽지 못했습니다.");
            return;
        }

        Random random = new Random();
        ArrayList<Student> candidates = new ArrayList<>(students);
        int selectionCount = Math.min(requestedCount, candidates.size());

        if (requestedCount > candidates.size()) {
            System.out.println("요청 인원(" + requestedCount + "명)이 명단 인원(" + candidates.size() + "명)보다 많아 "
                    + selectionCount + "명만 선택합니다.");
        }

        System.out.println("랜덤 선택 결과");
        for (int i = 0; i < selectionCount; i++) {
            int randomIndex = random.nextInt(candidates.size());
            Student selected = candidates.remove(randomIndex);
            System.out.println((i + 1) + ". " + selected.getName() + " (" + selected.getId() + ")");
        }
    }
}
