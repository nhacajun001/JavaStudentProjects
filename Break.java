public class Break {
    public static void main(String[] args) {

        int num = 0, sum = 0;
        System.out.println("odd numbers are : ");
        for (num = 1; num <= 10; num++) {
            if (num % 2 != 0) {
                System.out.println(num);

            }

        }
        sum = num + num;
        System.out.println("The sum of odd natural numbers is : " + sum);

    }
}

