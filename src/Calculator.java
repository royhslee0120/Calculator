import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("첫 번째 숫자를 입력하세요: ");
            int num1 = scanner.nextInt();

            if (num1 < 0) {
                System.out.println("양의 정수(0 포함)를 입력해주세요"); // 양의 정수(0 포함)를 입력하지 않은 경우
                return;
            }

            System.out.print("연산자를 입력하세요(+, -, *, /): ");
            char op = scanner.next().charAt(0);

            System.out.print("두 번째 숫자를 입력하세요: ");
            int num2 = scanner.nextInt();

            if (num2 < 0) {
                System.out.println("양의 정수(0 포함)를 입력해주세요"); // 양의 정수(0 포함)를 입력하지 않은 경우
                return;
            }

            int result = 0;

            switch (op) {
                case '+':
                    result = num1 + num2;
                    break;

                case '-':
                    result = num1 - num2;
                    break;

                case '*':
                    result = num1 * num2;
                    break;

                case '/':
                    // 0으로 나눌수 없도록
                    if (num2 == 0) {
                        System.out.println("나눗셈 연산에서 분모(두번째 숫자)에 0이 입력될 수 없습니다.");
                        return;
                    } else {
                        result = num1 / num2;
                        break;
                    }

                default:
                    System.out.println("지원하지 않는 연산자입니다."); // 정해진 연산자 입력하지 않을 시
                    return;
            }
            System.out.println("결과: " + result);

        } catch (InputMismatchException e) {
            System.out.println("양의 정수(0 포함)를 입력해주세요."); // 첫번째 숫자, 두번째 숫자에서 정수를 제외한 나머지를 입력한 경우
        }

    }
}
