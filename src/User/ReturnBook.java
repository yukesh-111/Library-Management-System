package User;
import java.util.Scanner;
import system.AddBook;
public class ReturnBook {

    Scanner sc = new Scanner(System.in);
    static AddBook addBook = new AddBook();
    private String bName;
    private int bookNums;


    void returnBook(){
        String author;
        System.out.println("Enter the book name:");
        bName = sc.nextLine();

        System.out.println("Enter the number of books wants to return:");
        bookNums = sc.nextInt();
        sc.nextLine();

        if(AddBook.mp.containsKey(bName)) {

            AddBook.bNum.put(this.bName,((AddBook.bNum.get(this.bName))+bookNums));
        }else {
            System.out.println("We doesn't have any details about this book.\n So, Enter Author name too.");
            author = sc.nextLine();
            try {
                addBook.mp.put(bName,author);
                // addBook.bNum.put(this.bName,((AddBook.bNum.get(this.bName))+bookNums));
                addBook.bNum.put(this.bName,bookNums);
            }
            catch (Exception e){
                System.out.println("Can't add Books in this library.");
                //addBook.bNum.put(this.bName,bookNums);
            }


        }
        //AddBook.bNum.put(this.bName,((AddBook.bNum.get(this.bName))+bookNums));
        System.out.println("Now, the Book details is: ");
        //System.out.println((addBook.bNum.get(this.bName)));
        for(String i : AddBook.mp.keySet()){
            System.out.println(i + "         " + ((AddBook.bNum.get(i))));
        }
    }
    public void verification(){
//        System.out.println("Enter your name: ");
//        String name = sc.nextLine();
        System.out.println("Enter your Roll No.: ");
        int roll = sc.nextInt();
        sc.nextLine();
//        System.out.println("Enter no. of books wants to return:");
//        int bookNum = sc.nextInt();
//        sc.nextLine();

        if(Borrow.mpLog.containsKey(roll) && Borrow.mpLogBookName.containsKey(bName)){
            if(Borrow.mpLogBook.get(roll)==bookNums){
                returnBook();
            } else if (Borrow.mpLogBook.get(roll)>=bookNums) {
                System.out.println("You took " + Borrow.mpLogBook.get(roll) + " book and returning only " + bookNums);
                System.out.println("When do you return " + (Borrow.mpLogBook.get(roll)-bookNums) + " Books?");
                sc.nextLine();
                Borrow.mpLogBook.put(roll,(Borrow.mpLogBook.get(roll)-bookNums));
                System.out.println("The remaining is given below: ");
                for (String i : Borrow.mpLogBookName.keySet()) {
                    System.out.println(i + "            " + Borrow.mpLogBookName.get(i));
                }
            }
        }else {
            System.out.println("You haven't taken any Books. Recheck your roll no. and come again.");
        }
    }

}
class MyException extends Exception{
    public MyException(String e){

    }
}
