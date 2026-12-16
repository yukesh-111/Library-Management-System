package User;
import system.AddBook;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public  class Borrow {


    private int roll;
    private String name;

    private String author;
    private String BName;
    private int BNum;

    Scanner sc = new Scanner(System.in);

    //Map<Integer,String> mpLog = new HashMap<>();

   public void verification(){
       System.out.println("Enter your name and Roll.No.");
       try{
           name = sc.nextLine();
       }catch(InputMismatchException e){
           System.out.println("Enter suitable input.");
           verification();
       }
       try {
           roll = sc.nextInt();

       }
        catch(InputMismatchException e){
        System.out.println("Enter suitable input.");
        verification();
            }
       sc.nextLine();
       //mpLog.put(roll,name);
       takeBook();
    }

    private void takeBook(){
        try{
        System.out.println("Enter Book name:");

            BName = sc.nextLine();
        }catch(InputMismatchException e){
            System.out.println("Enter suitable input.");
            takeBook();
        }
        try{
        System.out.println("Enter No. of Books you want:");

            BNum = sc.nextInt();
            if(BNum<0){
                System.out.println("Number of Books never be negative.");
                takeBook();
            }
        }catch(InputMismatchException e){
            System.out.println("Enter suitable input.");
            takeBook();
        }
        sc.nextLine();

        if(AddBook.mp.containsKey(BName) ){
                if( (AddBook.bNum.get(this.BName))>=BNum) {
                    //addBook.bNum.put(this.addBook.bName, (this.addBook.bookNum - BNum));
                    AddBook.bNum.put(this.BName, ((AddBook.bNum.get(this.BName))-BNum));



                    System.out.println("You took these Books:");
                    System.out.println(BName + "            " + BNum + " pcs");
                    System.out.println("The remaining is: ");
                    for (String i : AddBook.mp.keySet()) {
                        System.out.println(i + "            " + AddBook.bNum.get(i));
                    }
                    // System.out.println("The remaining is: " + addBook.mp.keySet());
                    if ((AddBook.bNum.get(this.BName)) == 0) {
                        AddBook.bNum.remove(BName);
                        AddBook.mp.remove(BName);
                    }
                }
                else {

                    System.out.println("We have only " + (AddBook.bNum.get(this.BName)) + " pcs of this books. please take less.");
                }
        }
        else {
            System.out.println(" We haven't found this book in our Library.");
        }

        //mp.remove(bName);




    }
}


