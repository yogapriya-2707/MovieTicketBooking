import java.math.BigInteger;
import java.util.Scanner;

public class Main {
    public static void main(String args[]){
        ViewerInterface viewer1 = new Viewer();
        ViewerInterface viewer2 = new Viewer();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your seats ");
        BigInteger seats = new BigInteger(sc.nextLine());
        System.out.println("Enter your Screen Type");
        String type = sc.nextLine();
        System.out.println("Enter your Snacks");
        String snacks = sc.nextLine();
        System.out.println("Enter your Snacks quantity ");
        BigInteger quantity = new BigInteger(sc.nextLine());
        viewer1.setNumberOfSeats(seats .intValue());
        viewer1.setScreenType(type);
        viewer1.setWantsSnacks(snacks);
        viewer1.setSanckQuantity(quantity.intValue());

        if(viewer1.getScreenType().equals("Gold")){
            System.out.println("VIEWER 1");
            ScreenInterface gold = new  GoldScreen("g234",500,150,viewer1);
            ScreenInterface [] arr = viewer1.getScreen();
            arr[0]=(gold);
            gold.calculateTicketPrice();
            gold.calculateSnackPrice();
            gold.generateBill();
            gold.applyDiscount();
            System.out.println(arr[0].getBookingId());
        }
        else{
            System.out.println("VIEWER 2");
            ScreenInterface silver = new  SilverScreen("s34",200,150,viewer1);
            ScreenInterface [] arr = viewer1.getScreen();
            arr[1]=(silver);
            silver .calculateTicketPrice();
            silver .calculateSnackPrice();
            silver .generateBill();
            silver .applyDiscount();
            System.out.println(arr[1].getBookingId());
        }

        System.out.println("Enter your seats ");
        BigInteger seat1 = new BigInteger(sc.nextLine());
        System.out.println("Enter your Screen Type");
        String type1 = sc.nextLine();
        System.out.println("Enter your Snacks");
        String snacks1 = sc.nextLine();
        System.out.println("Enter your Snacks quantity ");
        BigInteger quantity1 = new BigInteger(sc.nextLine());
        viewer2.setNumberOfSeats(seat1 .intValue());
        viewer2.setScreenType(type1);
        viewer2.setWantsSnacks(snacks1);
        viewer2.setSanckQuantity(quantity1.intValue());

        if(viewer2.getScreenType().equals("Gold")){
            System.out.println("VIEWER 1");
            ScreenInterface gold = new  GoldScreen("g2564",500,150,viewer2);
            ScreenInterface [] arr = viewer2.getScreen();
            arr[0]=(gold);
            gold.calculateTicketPrice();
            gold.calculateSnackPrice();
            gold.generateBill();
            gold.applyDiscount();
            System.out.println(arr[0].getBookingId());
        }
        else{
            System.out.println("VIEWER 2");
            ScreenInterface silver = new  SilverScreen("s874",200,150,viewer2);
            ScreenInterface [] arr = viewer2.getScreen();
            arr[1]=(silver);
            silver .calculateTicketPrice();
            silver .calculateSnackPrice();
            silver .generateBill();
            silver .applyDiscount();
            System.out.println(arr[1].getBookingId());
        }
        System.out.println("COMPARISON");
        ScreenInterface [] arr1 = viewer1.getScreen();
        ScreenInterface [] arr2 = viewer2.getScreen();
        if(arr1[0].getTotalBill()>arr2[1].getTotalBill()){
            System.out.println("Viewer 1 paid more");
        }
        else if(arr1[1].getTotalBill()<arr2[1].getTotalBill()){
            System.out.println("Viewer 2 paid more");
        }
        else{
            System.out.println("Both paid same amount");
        }
    }
}
