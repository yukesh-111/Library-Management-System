package system;

import java.util.Scanner;

public class Admin {

    private static int pass = 2026;
    static int count = 0;

    Scanner sc = new Scanner(System.in);


    AddBook addBook = new AddBook();
    //Mains main = new Mains();

    public void verification() {
        System.out.println("Enter password to access book inventory.");

        int passkey = sc.nextInt();
        sc.nextLine();
        if (pass != passkey) {
            System.out.println("You entered wrong password. Try again.");
            count++;


            while (count < 3) {
                verification();
            }
            System.exit(0);
        }
        else {
            addBook.BookInventory();



            while (addBook.addMore){
                addBook.BookInventory();
            }

        }
        System.out.println("You entered false.");
    }
}