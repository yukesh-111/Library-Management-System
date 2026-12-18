import User.Borrow;
import User.ReturnBook;
import system.Admin;

import java.util.Scanner;

public class Mains {

    static Admin admin = new Admin();
    static Borrow borrow = new Borrow();
    static ReturnBook returnBook = new ReturnBook();
   static Scanner sc = new Scanner(System.in);
    static void main(String[] args) {

        boolean usrsChoice = true;

        System.out.println("Welcome to Library Management System.");

        try {
            while (true){
                run();

            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }




    }

    private static void run(){
        int usrChoice;


        System.out.println("Which service you want to choose?");
        System.out.println("1.Access Admin panel.");
        System.out.println("2.Borrow Books.");
        System.out.println("3.Return Book.");
        System.out.println("4.Exit.");
        usrChoice=sc.nextInt();
        sc.nextLine();



        switch (usrChoice){
            case 1: {
                admin.verification();
                break;
            }
            case 2: {
                borrow.verification();
                break;
            }
            case 3: {
                returnBook.verification();
                break;
            }
            case 4: {
                System.exit(0);
            }
            default:
                System.out.println("Invalid Input.");
                break;
        }
    }
}
