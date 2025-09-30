public class Except {
    public static void main(String[] args) {

        int a = 1;

        while (a <= 10) {
            if (a == 3 || a == 9) {

                a++;
                continue;
            }
            System.out.println(a);
            a++;
        }
    }
}
