package ch07;

public class SwitchSolve {
    public static void main(String[] args){
        // ADMIN일 경우 "관리자 권한" 출력
        // USER일 경우 "일반 사용자" 출력
        // 둘 다 아닐 경우 "권한 없음" 출력
        String role = "ADMIN"; // "ADMIN" 또는 "USER"

        // switch로 구현
        switch (role){
            case "ADMIN":
                System.out.println("관리자 권한");
                break;
            case "USER":
                System.out.println("일반 사용자");
                break;
            default:
                System.out.println("권한 없음");
                break;
        }

        // Switch Expression으로 구현
        switch (role){
            case "ADMIN" -> System.out.println("관리자 권한");
            case "USER" -> System.out.println("일반 사용자");
            default -> System.out.println("권한 없음");
        }

        // SUN, SAT 경우 "주말" 출력
        // 나머지는 "평일" 출력
        // 그 밖에 경우 "알 수 없음" 출력
        String day = "SUN"; // SUN, MON, TUE, WED, THU, FRI, SAT

        // switch로 구현
        switch (day){
            case "MON":
            case "TUE":
            case "WED":
            case "THU":
            case "FRI":
                System.out.println("평일");
                break;
            case "SAT":
            case "SUN":
                System.out.println("주말");
                break;
            default:
                System.out.println("알 수 없음");
                break;

        }

        // Switch Expression으로 구현
        switch (day){
            case "SUN", "SAT" -> System.out.println("주말");
            case "MON", "TUE", "WED", "THU", "FRI" -> System.out.println("평일");
            default -> System.out.println("알 수 없음");
        }

        // 1이면 "하나"
        // 2이면 "둘"
        // 나머지는 "기타" 출력
        int number = 1; // 1 또는 2

        // switch로 구현
        String result ="";

        switch (number){
            case 1:
                result = "하나";
                break;
            case 2:
                result = "둘";
                break;
            default:
                result = "기타";
                break;

            }
        System.out.println(result);

        // Switch Expression으로 구현
        result = switch (number){
            case 1 -> "하나";
            case 2 -> "둘";
            default -> "기타";
        };
        System.out.println(result);


    }

}
