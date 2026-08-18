import java.util.Scanner;

class card
{
    private String rank;
    private String suit;
    card(String s1 , String s2)
    {
        this.rank = s1;
        this.suit = s2; 
    }
    @Override
     public String toString()
    {
        return (rank + " of " + suit);
    }
    @Override
    public boolean equals(Object obj)
    {
        card  c = (card)obj;
        if(rank == c.rank  &&  suit == c.suit)
        {
            System.out.println("same card found! " + rank + " of " + suit);
            return true;
        }
        else{
            return false;
        }
    }
}

class Prac3_2
{
    public static void main(String args[])
    {
        card c[] = new card[2];
        for(int i = 0 ; i < 2 ; i++)
        {
            Scanner sc = new Scanner(System.in);
            String s1 = sc.next();
            String s2 = sc.next();
            c[i] = new card(s1, s2);
        }
        int cnt = 0;
        for(int i = 0 ; i < c.length ; i++)
        {
            boolean found = false;
            for(int j = 0 ; j < i ; j++)
            {
                if(c[i].equals(c[j]))

                    {
                        found = true;
                        
                        break;
                    }
                
            }
            if(!found)
                {
                    cnt++;
                }
        }


    }
}