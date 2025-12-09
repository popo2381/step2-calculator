import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        int number=0;
        Calculator calculator = new Calculator();
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println();
            System.out.println("+--------------------------------+");
            System.out.println("|            계산기 메뉴           |");
            System.out.println("+--------------------------------+");
            System.out.println("| 1. 사칙연산 계산기                |");
            System.out.println("| 2. 결과 삭제 (remove)            |");
            System.out.println("| 3. 결과 수정 (set)               |");
            System.out.println("| 4. 전체 결과 출력 (get)           |");
            System.out.println("| 5. 종료 (exit)                  |");
            System.out.println("+--------------------------------+");
            System.out.print("원하는 메뉴 번호를 입력하세요: ");
            number = sc.nextInt();
            if (number == 1) {
                // 1. 사칙연산 계산기
                System.out.print("첫 번째 숫자를 입력하세요: ");
                int value1 = sc.nextInt();
                if (value1 < 0) {
                    System.out.println("양의 정수만 입력하세요.");
                    continue;
                }
                System.out.print("두 번째 숫자를 입력하세요: ");
                int value2 = sc.nextInt();
                if (value2 < 0) {
                    System.out.println("양의 정수만 입력하세요.");
                    continue;
                }
                System.out.print("사칙연산 기호를 입력하세요 (+ - * /) : ");
                char operator = sc.next().charAt(0);
                // 예외처리
                try {
                    int result = calculator.calculate(value1, value2, operator);
                    System.out.println("결과: " + result);
                } catch (ArithmeticException | IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
            } else if(number == 2) {
                // 2. 결과 삭제 (가장 오래된 결과 기록 삭제)
                calculator.removeResult();
                System.out.println("결과 기록 출력: " + calculator.getResults());
            } else if(number == 3) {
                // 3. 결과 수정 (set)
                System.out.println("결과 기록 출력: " + calculator.getResults());
                System.out.println("수정하려는 값과 새롭게 저장할 값을 입력하세요. ");
                System.out.print("수정하려는 값: ");
                int setValue = sc.nextInt();
                System.out.print("새롭게 저장할 값: ");
                int newValue = sc.nextInt();
                calculator.setResult(setValue, newValue);
                System.out.println("결과 기록 출력: " + calculator.getResults());
            } else if(number == 4) {
                // 4. 전체 결과 기록 출력
                System.out.println("결과 기록 출력: " + calculator.getResults());
            }
            else if(number == 5) {
                // 5. 종료 (exit)
                break;
            }
        }
    }
}