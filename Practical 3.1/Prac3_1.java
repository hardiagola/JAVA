import java.util.Scanner;

class point
{
    private int x;
    private int y;

    point(int x,int y)
    {
        this.x = x;
        this.y = y;
    }
   
    @Override
   public String toString()
    {
       return "("+x+","+y+")";
    }
     @Override
         public boolean equals(Object obj)
        {
            point p = (point)obj;
                if(this.x == p.x && this.y == p.y)
                {
                    return true;
                }
                return false;

       } 
}

class Prac3_1
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        point p[] = new point[5];
        int cnt = 0;

        System.out.println("Enter 5 points:");
        for(int i =0 ; i < p.length ; i++)
        {
            int x = sc.nextInt();
            int y = sc.nextInt();
            p[i] = new point(x, y);
        }

         
        for(int i = 0 ; i < p.length ; i++)
        {
            boolean found = false;
            for(int j = 0 ; j < i ; j++)
            {
                if(p[i].equals(p[j]))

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
        System.out.println("5 pairs : Same pairs:"  + cnt + " Distict pairs :" + (5 - cnt));
    }
}