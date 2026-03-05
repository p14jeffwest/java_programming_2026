package ch03;

public class MatrixDataProcess {
    public static void main(String[] args) {
        // 행(Row): 설비 1, 2, 3
        // 열(Col): [0]온도, [1]압력, [2]진동
        double[][] sensorData = {
                { 85.5, 100.2, 0.5 }, // 설비 1
                { 86.2, 101.5, 0.7 }, // 설비 2
                { 84.8, 99.8, 0.4 } // 설비 3
        };

        double tempSum = 0.0;

        // 데이터의 행(row) 개수만큼 반복
        for (int i = 0; i < sensorData.length; i++) {
            // 온도는 0번째 열(Column)에 위치함
            tempSum += sensorData[i][0];
        }

        double averageTemp = tempSum / sensorData.length;
        System.out.println("설비 평균 온도: " + averageTemp);
    }
}
