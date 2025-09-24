import java.util.Scanner;

public class Extra {
    public static void main(String[] args) {

        int count = 1;

        System.out.println("This is the Multiplication table for the number 5");

        while(count <= 10){
           int sum = 5 * count;
            System.out.println("5 x " + count + " = " + sum);
            count++;
        }
    }
}
