package system;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class AddBook {


    protected boolean addMore;

    Scanner sc = new Scanner(System.in);
  public static Map<String, String> mp = new HashMap<>();
   public static Map<String, Integer> bNum = new HashMap<>();
    public static String bName;
    String author;


    protected void BookInventory() {


         int bookNum;
        System.out.println("Enter Book name:");
        bName = sc.nextLine();

        System.out.println("Enter Author name:");
        author = sc.nextLine();

        System.out.println("Enter number of " + bName);
        bookNum = sc.nextInt();
        sc.nextLine();



        //Special Feature
//        for(String i : mp.keySet()){
//            if(i.contains(bName)){
//                System.out.println("You already have this Book with Book Name:" + bName + " and Author is: " + mp.get(bName));
//                System.out.println("You want to override the existing details?");
//                usrChoice = sc.nextBoolean();
//                sc.nextLine();
//
//                if(usrChoice){
//                    bNum.put(bName,bookNum);
//                    mp.put(bName, author);
//                }
//            }else {
//                bNum.put(bName,bookNum);
//                mp.put(bName, author);
//            }
//        }
        bNum.put(bName,bookNum);
        mp.put(bName, author);


        System.out.println("Book List is:");
        System.out.println("Book Name" + "        : " + "No. of Books");
        System.out.println("------------------------------------------------------");
        for(String i : mp.keySet()){
        System.out.println(i + "        : " + bNum.get(i) + " pcs");
        }

        System.out.println("Wants to add more?");
        addMore = sc.nextBoolean();
        sc.nextLine();


    }

//    static void main(String[] args) {
//        AddBook addBook = new AddBook();
//        addBook.BookInventory();
// }
    }

