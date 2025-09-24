public class Bye {
    public static void main(String[] args) {

        int Sysadmin_ID = 1224;
        String Sysadmin_Password = "abcd";

        while(true){
            if (Sysadmin_Password == "abcd" && Sysadmin_ID == 1234){
                System.out.println("Access the management system");
                break;
            }else{
                System.out.println(Sysadmin_ID + "Sysadmin ID or Password is incorrect! Please try again ");
                break;
            }
        }


    }


}
