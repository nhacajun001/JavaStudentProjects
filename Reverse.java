public class Reverse {
    public static void main(String[] args) {

        int num_1 = - 1234;
        int num_2 = 0;

        while(num_1 != 0){
            int rev = num_1 % 10;
            num_2 = (num_2 * 10) + rev;
            num_1 = (num_1 / 10);

        }
        System.out.println(num_2);
    }
}
