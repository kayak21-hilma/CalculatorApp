import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("===簡単な電卓アプリ===");
        System.out.print("1つ目の数字を入力してください");
        double num1 = scanner.nextDouble();
        System.out.print("2つ目の数字を入力してください");
        double num2 = scanner.nextDouble();
        System.out.print("3つ目の数字を入力してください");
        double num3 = scanner.nextDouble();

        System.out.print("演算子を入力してください (+, -, *, /): ");
        String operator = scanner.next();

        double result;

        switch (operator) {
            case "+":
                result = num1 + num2 + num3;
                break;
            case "-":
                result = num1 - num2 - num3;
                if (num2 == 0 && num3 == 0) {
                    System.out.println("エラー: 0を引くことはできません。");
                    return;
                }
                break;
            case "*":
                result = num1 * num2 * num3;
                break;
            case "/":
                if (num2 == 0) {
                    System.out.println("エラー: 0で割ることはできません。");
                    return;
                }
                result = num1 / num2;
                break;
            default:
                System.out.println("無効な演算子です。");
                return;
        }
        System.out.println("結果：" + result);
        scanner.close();
        System.out.println("アプリを終了します。");
    }
}