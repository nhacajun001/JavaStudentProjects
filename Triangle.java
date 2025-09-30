public class Triangle {
    public static void main(String[] args) {
        int a = 1, b = 9, c = 5;

        if(a + b > c && a + c > b && b + c > a) {
            if(a == b && b == c) {
                System.out.println("Triangle is an equilateral triangle");
            } else if(a == b || a == c || b == c) {
                System.out.println("Triangle is an isosceles triangle");
            } else {
                System.out.println("Triangle is a scalene triangle");
            }
        } else {
            System.out.println("Not a valid triangle");
        }
    }
}
