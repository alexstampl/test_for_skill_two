import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int operand1 = scanner.nextInt(); //считывает число
        /*Метод next() класса Scanner считывает строку,
        а метод charAt(0) позволяет взять первый символ в этой строке.
        так мы получаем операцию, которую нужно выполнить*/
        char operation = scanner.next().charAt(0);
        int operand2 = scanner.nextInt();

        Calculate resault = new Calculate();

        var res = resault.search(operand1, operation, operand2);

        if (res == 'd'){
            System.out.println("Вы ввели неподерживаему операцию");
        }
        else {
            System.out.println(res);
        }

        System.out.println("test, можно стереть");
    }

}
