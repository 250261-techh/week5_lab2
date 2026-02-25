import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        System.out.println("Enter your Seat number");
        Scanner in1 = new Scanner(System.in);
        String seatN = in1.next();
        System.out.println("Enter your Gate");
        Scanner in2 = new Scanner(System.in);
        String gatee = in2.next();
        System.out.println("Enter your flight ID");
        Scanner in3 = new Scanner(System.in);
        String fID = in3.next();
        System.out.println("Enter your destination");
        Scanner in4 = new Scanner(System.in);
        String dest = in4.next();
        Flight flight = new Flight(fID, dest, seatN, gatee);



    }
}
