public class Switch {
    public static void main(String[] args) {

        int input_1 = 1, input_2 = 2, input_3 = 3, input;



        switch(input_2){
            case 1 : input_1 = 1;
                System.out.println("Access to the Auto Management System.");
                break;
            case 2 : input_2 = 2;
                System.out.println("Access the User Auto Renting System");
                break;
            case 3 : input_3 = 3;
                System.out.println("Exit");
                break;
            default :
                System.out.println("Bastard");
        }



    }
}
