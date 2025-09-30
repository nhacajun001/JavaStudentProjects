public class Largest {
    public static void main(String []args){
        int a = 101, b = 99, c = 87;

        if(a > b && a > c){
            System.out.println("a is the largest");
        }if(b > a && b > c){
            System.out.println("b is the largest");
        }else if (c > a && c > b){
            System.out.println("c is the largest");
        }
    }
}
