public class Leapyear {
    public static void main(String[] args) {

        int leap_year = 2028;

        if (leap_year % 4 == 0 && leap_year / 100 != 0 || leap_year / 400 == 0) {
            System.out.println(leap_year + " is a leap year");
        } else {
            System.out.println(leap_year + "Leap year is not a leap year");
        }

    }
}
