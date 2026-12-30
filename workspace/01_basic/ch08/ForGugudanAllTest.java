package ch08;

// 2 ~ 9 단 출력
// 2 x 1 = 2 3 x 1 = 3 4 x 1 = 4 ...
// 2 x 2 = 4 ...
// ...
// 2 x 9 = 18 ...
public class ForGugudanAllTest {
    public static void main(String[] args){
        for(int i=1; i<=9; i++){ // 1 ~ 9 행
            for(int j=2; j<=9; j++){ // 2 ~ 9 단
                System.out.printf("%d x %d = %d\t", j, i, j*i);
            }
            System.out.println();

        }
    }
}
