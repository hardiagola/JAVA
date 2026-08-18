import java.util.Scanner;
enum coin {ONE , TWO , FIVE , TEN};

public class prac1
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Snack price: 15");
        System.out.println("Insert coins : (ONE , TWO , FIVE , TEN)");
          int total = 0 ;
          while(total < 15)
          {
            System.out.println("Coin: ");
            String input = sc.next().toUpperCase();
            coin c = coin.valueOf(input);

          int result =  switch (c)
          {
            case ONE -> 1 ;
            case TWO -> 2 ;
            case FIVE -> 5 ;
            case TEN -> 10 ;

          };
          total += result;
          System.out.println("Inserted so far : " + total);
          }
          if(total >= 15)
          {
            int p = total - 15;
            System.out.println("Paid. Change : " + p);
          }
    }
}