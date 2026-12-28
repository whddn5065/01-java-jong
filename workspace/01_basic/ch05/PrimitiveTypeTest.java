package ch05;

public class PrimitiveTypeTest {
    public static void main(String[] args){ // main 메서드: 자바 프로그램의 시작점
        // 주석
        int age; // 1. 변수 선언
        age = 25; // 2. 변수에 값 할당
        System.out.println(age); // 콘솔에 지정한 값을 출력하고 줄바꿈
        age = 30; // 변수의 값을 재할당
        System.out.println(age); // 콘솔에 지정한 값을 출력하고 줄바꿈

        int score = 100; // 3. 변수 선언과 동시에 값 할당
        System.out.println(score);

        byte b = 127;
        System.out.println(b);

        short s = 10000;
        System.out.println(s);

        int num = 100000000;
        System.out.println(num);

        long higNum = 10000000000L; // 기본값이 int로 되어있어 맨 뒤에 L를 붙여 줘야 함
        System.out.println(higNum);

        double pi = 3.1415926535;
        System.out.println(pi);
        // 반지름이 5인 원의 넓이를 계산해서 출력
        System.out.println(pi * 5 * 5);
        // 반지름이 4인 원의 넓이를 계산해서 출력
        System.out.println(pi * 4 * 4);

        float shortPi = 3.14F; // 기본값이 double로 되어있어 맨 뒤에 F를 붙여 줘야 함
        System.out.println(shortPi);

        boolean isGood =  true;
        System.out.println(isGood);

        boolean isMan = false;
        System.out.println(isMan);

        char grade = 'A';
        System.out.println(grade);

        // 문자열: 2글자 이상의 문자들을 저장
        // String / 큰따옴표에 문자를 묶어서 표현

        String firstName = "멋쟁이";
        String lastName = "사자처럼";
        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(firstName + lastName);
        System.out.println(firstName + " " + lastName);

        // final: 상수 선언
        final double Pi = 3.1415926535;
        // 반지름이 5인 원의 넓이를 계산해서 출력
        System.out.println(Pi * 5 * 5);
        // 반지름이 4인 원의 넓이를 계산해서 출력
        // Pi = 3.14; // 상수는 재할당을 할 수 없음
        System.out.println(Pi * 4 * 4);



    }
}
