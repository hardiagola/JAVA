import java.util.Scanner;
record vehical( String id, String name){};

public class prac1_2 {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int i = 0;
        int total = 0;
        int bike_count=0;
        int car_count=0;
        int truck_count=0;
        while(i == 0)
        {
            System.out.println("Enter vehical id : ( or done): ");
            String vid = sc.next().toLowerCase();
            

            
            if(vid.equals("done"))
            { 
                i = 1;
                System.out.println("Total toll collected : " + total);
                System.out.print("Most frequent : " );
                if(bike_count > car_count )
                {
                    if(bike_count > truck_count)
                    System.out.print("bike");

                    else{
                        System.out.print("truck");
                    }
                }
                else
                {
                    System.out.print("car");
                }
               
            }
            else{
                System.out.println("Enter vehical Type(bike, car , truck):");
                String vtype = sc.next().toLowerCase();

                vehical v = new vehical(vid , vtype);


                if(vtype.equals("bike"))
                {
                    total = total + 20;
                    bike_count++;
                    System.out.println(v.id() + "  " + v.name()  + " pays " + 20);
                }
                else if(vtype.equals("car"))
                {
                    total = total + 50;
                    car_count++;
                    System.out.println( v.id() + " " + v.name() + " pays " + 50);
                }
                else if(vtype.equals("truck"))
                {
                    total = total + 150;
                    truck_count++;
                    System.out.println(v.id() + " " + v.name()+ " " + " pays " + 150);
                }
                else
                {
                    System.out.println( v.id() + " "  + v.name() +  " pays " + 0);
                }
            }
            
        }

    }
    
}
