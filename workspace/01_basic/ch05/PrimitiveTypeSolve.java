package ch05;

// 완성본은 ch05.PrimitiveTypeSolve.java로 작성하세요.
public class PrimitiveTypeSolve {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] 기본 자료형과 변수 선언 ===");
        // [문제 1-1] 이름, 나이, 키, 학점, 수강 여부(true)를 알맞은 자료형의 변수로 선언하고 출력하세요.
        // 힌트: String, int, double, char, boolean
        String name = "전종우";// 이 부분을 수정하세요.
        System.out.println(name);

        int age = 25; // 이 부분을 수정하세요.
        System.out.println(age);

        double height = 174.5; // 이 부분을 수정하세요.
        System.out.println(height);

        char grade = 'C'; // 이 부분을 수정하세요.
        System.out.println(grade);

        boolean isEnrolled = true; // 이 부분을 수정하세요.
        System.out.println(isEnrolled);

        System.out.println("이름: " + name + ", 나이: " + age + ", 키: " + height + ", 학점: " + grade + ", 수강 여부: " + isEnrolled);

        System.out.println("\n=== [문제 2] long 리터럴과 상수 ===");
        // [문제 2-1] 30억을 저장하는 long 변수 worldPop을 선언하고 출력하세요.
        // 힌트: int 범위를 넘는 정수 리터럴 끝에는 L을 붙입니다.
        long worldPop = 3000000000L; // 이 부분을 수정하세요.
        System.out.println("값: " + worldPop); // 3000000000

        // [문제 2-2] 원주율 상수 PI(3.14)를 이용해 반지름 5인 원의 넓이를 구하여 출력하세요.
        final double PI = 3.14;
        int radius = 5;
        double area = 3.14; // 이 부분을 수정하세요.
        System.out.println(area * 5 * 5); // 78.5
        System.out.println(PI * 5 * 5);
    }
}
