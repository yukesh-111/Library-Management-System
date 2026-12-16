package system;

import java.util.Scanner;

public class Admin {

    private static int pass = 2026;
    static int count = 0;

    Scanner sc = new Scanner(System.in);


    AddBook addBook = new AddBook();


    public void verification() {

        while (count < 3) {
            System.out.println("Enter password to access book inventory.");

            int passkey = sc.nextInt();
            sc.nextLine();
            if (pass != passkey) {
                System.out.println("You entered wrong password. Try again.");
                count++;



            } else {
                addBook.BookInventory();


                while (addBook.addMore) {
                    addBook.BookInventory();
                }
                count = 3;
            }

        }
    }
}

