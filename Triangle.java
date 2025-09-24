public class Triangle {
    public static void main(String[]args){

        int a = 5, b = 5, c = 8;

        if(a == b && b == c ){
            System.out.println("it is an equilateral triangle");
            }

        else if(a == b || a == c || b == c ){
            System.out.println("it is an isosceles triangle");
        }


    }
}
