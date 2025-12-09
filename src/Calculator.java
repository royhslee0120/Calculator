import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("첫 번째 숫자를 입력하세요: ");
        int num1 = scanner.nextInt();

        System.out.print("연산자를 입력하세요(+, -, *, /): ");
        char op = scanner.next().charAt(0);

        System.out.print("두 번째 숫자를 입력하세요: ");
        int num2 = scanner.nextInt();

    }
}
