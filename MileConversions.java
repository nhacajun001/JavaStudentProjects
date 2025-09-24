public class MileConversions {
    public static void main(String[] args) {

        /* assign the value of miles using the double variable to have the decimal */

        double miles = 7;

        /* assign the values of inch, foot, and yard using the final double variable as the values do not change*/

        final double inch = 63360;
        final double foot = 5280;
        final double yard = 1760;

        //type the operation//

        double inches = miles*inch;
        double feet = miles*foot;
        double yards = miles*yard;

        /* print out the output with the appropriate sentence */

        System.out.print("7.0 miles is " +inches + " inches,or " + feet + " feet,or " +yards+ " yards");

    }
}
