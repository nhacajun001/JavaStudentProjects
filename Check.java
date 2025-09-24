public class Check {
    public static void main(String []args){

        int NUM_1 = 19;

        switch(NUM_1%2){
            case 0:
                System.out.println("Number is even");
                break;
            case 1 :
                System.out.println("Number is odd");
                break;
            default:
                System.out.println("error");
        }
    }
}
