public class Factorial {
    public static void main(String[] args) {

        int x = 1;
        int y = 1;

        do {
            x = x * y;
            y++;

        }while(y <= 5);
        System.out.println("the factorial of 5 is : " +x);
    }
}
