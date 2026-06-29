package online;
import java.util.Scanner;

public class onlinereservationtraintickets {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String userId;
        String password;
        String passengerName;
        String trainNumber;
        String classType;
        String journeyDate;
        String fromPlace;
        String toPlace;
        String pnrNumber = "PNR12345"; 


        String enteredPNR;


        int choice;
        
        boolean isReserved = false;


        System.out.println("  ONLINE RESERVATION SYSTEM ");
        System.out.println("---  LOGIN FORM  ---");

        System.out.print("Enter User ID   : ");
        userId = sc.nextLine();  

        System.out.print("Enter Password  : ");
        password = sc.nextLine(); 

        if (userId.equals("admin") && password.equals("1234")) {

            System.out.println("Login Successful! Welcome " + userId);

            choice = 0; 

            while (choice != 3) {  

                
                System.out.println("         MAIN MENU               ");
                System.out.println("1. Make Reservation");
                System.out.println("2. Cancel Reservation");
                System.out.println("3. Exit");
                System.out.print("Your Choice : ");

                choice = sc.nextInt();   
                sc.nextLine();

                if (choice == 1) {

                    System.out.println("\n--- RESERVATION FORM ---");

                    System.out.print("Enter Your Name         : ");
                    passengerName = sc.nextLine();

                    System.out.print("Enter Train Number      : ");
                    trainNumber = sc.nextLine();
                    if (trainNumber.equals("12301")) {
                        System.out.println("Train Name (Auto)       : Rajdhani Express");
                    } else if (trainNumber.equals("12302")) {
                        System.out.println("Train Name (Auto)       : Shatabdi Express");
                    } else {
                        System.out.println("Train Name (Auto)       : General Express");
                    }

                    System.out.print("Enter Class (1A/2A/SL)  : ");
                    classType = sc.nextLine();

                    System.out.print("Enter Date (DD/MM/YYYY) : ");
                    journeyDate = sc.nextLine();

                    System.out.print("Enter From Place        : ");
                    fromPlace = sc.nextLine();

                    System.out.print("Enter To Place          : ");
                    toPlace = sc.nextLine();

                    isReserved = true;
                    System.out.println("\n--- BOOKING CONFIRMED ---");
                    System.out.println("PNR Number  : " + pnrNumber);
                    System.out.println("Name        : " + passengerName);
                    System.out.println("Train No    : " + trainNumber);
                    System.out.println("Class       : " + classType);
                    System.out.println("Date        : " + journeyDate);
                    System.out.println("From        : " + fromPlace);
                    System.out.println("To          : " + toPlace);
                    System.out.println("Save your PNR Number for cancellation!");


                } else if (choice == 2) {

                    System.out.println("\n--- CANCELLATION FORM ---");

                    System.out.print("Enter PNR Number : ");
                    enteredPNR = sc.nextLine();
                    if (enteredPNR.equals(pnrNumber) && isReserved == true) {

                        System.out.println("Ticket Found! PNR : " + enteredPNR);
                        System.out.print("Confirm Cancel? (yes/no) : ");
                        String confirm = sc.nextLine();

                        if (confirm.equals("yes")) {
                            isReserved = false; 
                            System.out.println("Ticket Cancelled Successfully!");
                        } else {
                            System.out.println("Cancellation Not Confirmed.");
                        }

                    } else {
                        System.out.println("PNR Not Found or No Reservation Made!");
                    }

                } else if (choice == 3) {

                    System.out.println("Thank you! Goodbye.");

                } else {

                    System.out.println("Wrong choice! Enter 1, 2 or 3 only.");

                }

            }

        } else {
            
            System.out.println("Wrong ID or Password! Access Denied.");
        }

        sc.close(); 

    } 

} 
