package Practical 3.2;

class Sample 
{
    Sample(int a )
    {

    }
}
public class Test123 {
    public static void main(String[] args) {
        Object o = new Object[3];
        Sample s = new Sample(10);
        Sample s1 = new Sample(10);
        Sample s2 = new Sample(10);
        for(int i=0;i<3;i++)
        {
            o[i]=s;
        }
    }
    
}
