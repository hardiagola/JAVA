import java.util.Scanner;
class CinnemaShow
{
    private String title;
    private int a_seats;
    private final int capacity = 100;
    private static int totalBooked = 0 ;

    CinnemaShow(String title , int  cap)
    {
        this.title = title;
        this.a_seats = this.capacity; 
    }
    CinnemaShow(String title)
    {
        this.title = title;
        this.a_seats = this.capacity;
    }
    boolean book(int n)
    {
        if(n <= a_seats)
        {
            a_seats -= n;
            totalBooked +=n;
            return true;
        }
        else{
            System.out.println("Available Seats are not enough!");
            return false;
        }
    }
    void cancel(int n)
    {
        if(a_seats + n > capacity)
        {
            return;
        }
        else{
            a_seats += n;
            totalBooked -= n;
        }
    }
    int get_a_seats()
    {
        return a_seats;
    }
    static int get_totalbookd()
    {
        return totalBooked;
    }

}
class Prac2_2 {
    public static void main(String[] args) {
        CinnemaShow c = new CinnemaShow("PVR");
        int choice = 0;
        while(choice != 5)
        {
        System.out.println("------------------------------------------------------");
        System.out.println("Enter your choice:");
        System.out.println("1.book");
        System.out.println("2.cancel");
        System.out.println("3.view total booked seats");
        System.out.println("4.view total available seats");
        System.out.println("5.Exit");

        System.out.println("------------------------------------------------------");

        
        Scanner sc = new Scanner(System.in);
        choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Enter number of seats to be booked:");
                int n1 = sc.nextInt();
                c.book(n1);
                break;
        
            case 2:
                System.out.println("Enter number of seats to be canceled:");
                int n2 = sc.nextInt();
                c.cancel(n2);
                break;

            case 3:
                System.out.println("-------------------------------");
                System.out.print("|");
                System.out.print("Total booked seats :" + CinnemaShow.get_totalbookd());
                System.out.println("|");
                System.out.println("-------------------------------");
                break;
            case 4:
                System.out.println("------------------------");
                System.out.print("|");
                System.out.print("Available seats :" + c.get_a_seats());
                System.out.println("|");
                System.out.println("------------------------");

                break;
            case 5:
                System.out.println("-------------------");
                System.out.print("|");
                System.out.print("Thank you! ");
                System.out.println("|");
                System.out.println("-------------------");
                break;
           
                default:
                System.out.println("Please enter valid choice !");
                break;
        }
    }
        
    }
}
