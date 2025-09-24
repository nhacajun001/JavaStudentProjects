public class RENT {
    public static void main(String []args){

        int CAR_RENT_DAYS = 55, BUS_RENT_DAYS = 45, VEHICLES_RENT_DAYS = 30;
        double CAR_PRICE_DAY = 59.99, BUS_PRICE_DAY = 99.99, VEHICLE_PRICE_DAY = 159.99;
        double CAR_DISCOUNT, BUS_DISCOUNT, VEHICLE_DISCOUNT;
        double CAR_TOTAL = CAR_RENT_DAYS * CAR_PRICE_DAY, BUS_TOTAL = BUS_RENT_DAYS * BUS_PRICE_DAY, VEHICLE_TOTAL = VEHICLES_RENT_DAYS * VEHICLE_PRICE_DAY;

        if(CAR_RENT_DAYS > 7 && CAR_RENT_DAYS <= 30){
            CAR_DISCOUNT = 0.9;
            System.out.println("The total price for renting car is : " + CAR_DISCOUNT * CAR_TOTAL);
        }
        else if(CAR_RENT_DAYS > 30 && CAR_RENT_DAYS <= 150) {
            CAR_DISCOUNT = 0.8;
            System.out.println("The total price for renting car is: " + CAR_DISCOUNT * CAR_TOTAL);
        }else{
            System.out.println("The total price for renting car is: "+ CAR_TOTAL * 0.7);
        }
        if(BUS_RENT_DAYS >= 3 && BUS_RENT_DAYS < 7){
            BUS_DISCOUNT = 0.9;
            System.out.println("The total price for renting bus is : " + BUS_DISCOUNT * BUS_TOTAL);
        }
        else if(BUS_RENT_DAYS >= 7 && BUS_RENT_DAYS < 30) {
            BUS_DISCOUNT = 0.8;
            System.out.println("The total price for renting bus is: " + BUS_DISCOUNT * BUS_TOTAL);
        }else{
            System.out.println("The total price for renting bus is: "+ BUS_TOTAL * 0.7);
        }
        if(VEHICLES_RENT_DAYS > 3 && VEHICLES_RENT_DAYS <= 7){
            VEHICLE_DISCOUNT = 0.8;
            System.out.println("The total price for renting vehicle is : "+ VEHICLE_DISCOUNT * VEHICLE_TOTAL);
        }
        else if(VEHICLES_RENT_DAYS > 7 && VEHICLES_RENT_DAYS <= 15) {
            VEHICLE_DISCOUNT = 0.7;
            System.out.println("The total price for renting vehicle is: " + VEHICLE_DISCOUNT * VEHICLE_TOTAL);
        }
        else if(VEHICLES_RENT_DAYS > 15 && VEHICLES_RENT_DAYS <= 30) {
            VEHICLE_DISCOUNT = 0.6;
            System.out.println("The total price for renting vehicle is: " + VEHICLE_DISCOUNT * VEHICLE_TOTAL);
        }
        else if(VEHICLES_RENT_DAYS > 30 && VEHICLES_RENT_DAYS <= 150) {
            VEHICLE_DISCOUNT = 0.5;
            System.out.println("The total price for renting vehicle is: " + VEHICLE_DISCOUNT * VEHICLE_TOTAL);
        }else{
            System.out.println("The total amount would be : " + VEHICLE_TOTAL * 0.4);
        }




    }
}
