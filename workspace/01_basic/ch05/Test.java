package ch05;

public class Test {
    public static void main(String[] args){
        String name = "하루";
        int age = 6;
        double height = 175.58;

        System.out.print("이름: " + name + ", "); // 줄바꿈 없음
        System.out.println("나이: " + age); // 출력 후 줄바꿈
        // 형식 지정자(%d 정수, %f 실수, %s 문자열, %n 줄바꿈 등)를 활용하여 서식에 맞게 출력합니다.
        System.out.printf("이름: %s, %n나이: %d,%n키: %.1f%n", name, age, height);
    }
}
