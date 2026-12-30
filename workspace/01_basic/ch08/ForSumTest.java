package ch08;

public class ForSumTest {
    public static void main(String[] args){
        System.out.println("=== [문제 1] for 문으로 1~10 합계 구하기 ===");

        // while
        /*
        int i = 1;
        int sum = 0;

        while (i <= 10) {
            sum += i;
            i++;

            // [문제 1] while 문을 사용하여 1부터 10까지의 합계를 sum에 누적하세요.
            // 이곳에 while 문을 작성하세요.

        }
         */
        int sum = 0;
        for(int i = 1; i <= 10; i++){
            sum += i;
        }
        System.out.println("1부터 10까지의 합: " + sum); // 55
    }
}
