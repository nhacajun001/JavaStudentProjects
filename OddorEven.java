public class OddorEven {
    public static void main(String []args){

        int a = 109;

        switch (a % 2){
            case 0:
                System.out.println("Number is even");
                break;
            default:
                System.out.println("Number is odd");
        }
    }
}
