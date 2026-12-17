package MyJavaProject_And_PraticeQuestion.Reservebooking;

import java.util.Scanner;

public class FlightFunctions {
    static String source;
    static String destination;
    static String airlineName;
    static byte noOfPassengers;
    static double ticketPrice = 3499.50;
    static double bookingPrice, finalTicketPrice;
    static boolean  bookingStatus=true;
    static String passengerCategory;
    static double discount = 0.0;

    static void setBookingDetails(){
        Scanner sc =new Scanner(System.in);
        System.out.println("Please enter the airline name, sure, Destination");
         airlineName = sc.next();
         source  = sc.next();
         destination = sc.next();
         System.out.println("The ticket price is Rs. "+ ticketPrice);
        System.out.println("please enter the no of passenger");
        noOfPassengers = sc.nextByte();
        System.out.println("Please enter the passenger categeories as 'regular' or 'student'  or armed forces '?'");
        sc.nextLine();
        passengerCategory = sc.nextLine();
        if (noOfPassengers>0 && noOfPassengers <=5){
            bookingPrice = noOfPassengers * ticketPrice;
            switch (passengerCategory){
                case "regular":
                    discount = 5.0;
                    break;

                case "student":
                    discount  = 10.0;
                    break;

                case "armed force":
                    discount = 20.0;
                    break;
                default:
                    System.out.println("Please prvide valid category");
            }
            bookingStatus = true;
        }
        else{
            System.err.println("Your booking can not be processed, as number of passenger must be 1 or more");
            bookingPrice = 0;
        }
        sc.close();
    }
    static double calculateFinalTicketFare(double percent){
        discount = percent;
        double amoutToPay = bookingPrice - bookingPrice*discount/100;
        return  amoutToPay;
    }
    static void displayBookingInformation(){
        System.out.println("\n*****************************************");
        System.out.println("Your Flight booking details are follows");
        System.out.println("AirLine Name: "+ airlineName);
        System.out.println("From: "+source);
        System.out.println("To: "+destination);
        System.out.println("No of passenger: "+ noOfPassengers);
        System.out.println("After "+discount+" %discount, the total booking amount is Rs."+finalTicketPrice);


    }


    public static void main(String[] args){
        setBookingDetails();
        finalTicketPrice = calculateFinalTicketFare(5.0);
        if (bookingStatus){
            System.out.println("you need to pay rupees Rs. "+finalTicketPrice);
            bookingStatus =true;
            System.out.println("Your booking is confirm.");
        }
        System.out.println("You need to pay rupees RS, "+finalTicketPrice);

        bookingStatus = true;
        System.out.println("You booking is conformed.");

        displayBookingInformation();
    }
}
