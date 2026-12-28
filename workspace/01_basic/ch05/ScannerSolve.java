package ch05;

import java.util.Scanner;

// 완성본은 ch05.ScannerSolve.java로 작성하세요.
public class ScannerSolve {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] Scanner로 두 수의 합계와 평균 출력 ===");
        Scanner scanner = new Scanner(System.in);

        // 이름 출력
        System.out.print("이름: ");
        String name = scanner.nextLine();

        // 국어 점수 출력
        System.out.print("국어 점수: ");
        int korscore = scanner.nextInt();

        // 영어 점수 출력
        System.out.print("영어 점수: ");
        int engscore = scanner.nextInt();

        // 총점 , 평균 계산 정보
        int totalscore = korscore + engscore;
        double avgscore = totalscore / 2.0;

        System.out.printf("입력결과: - 이름: %s, 총점: %d, 평균: %.1f", name, totalscore, avgscore);

        // [문제 1] 사용자에게 이름(문자열), 국어 점수(정수), 영어 점수(정수)를 입력받아
        // 이름, 총점, 평균(소수 첫째 자리)을 출력하세요.
        // 힌트: nextLine(), nextInt(), System.out.printf()를 활용하세요.
        // 예상 출력 (입력 예: 하루, 90, 85):
        // 하루님의 총점: 175, 평균: 87.5

        // 이곳에 코드를 작성하세요.

        scanner.close();
    }
}

