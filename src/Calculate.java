public class Calculate {
    public static double search(double a, char o, double b){
        switch (o){
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                return a / b;
            default:
                return 'd';

        }
    }
}


