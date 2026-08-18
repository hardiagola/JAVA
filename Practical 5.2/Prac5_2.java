abstract class emp{
    String name;
    int id;
    emp(String name , int id)
    {
        this.id = id;
        this.name = name;
    }
    abstract float salary();
}
class fulltime extends emp
{
    float fixed = 1000000.0f;
    fulltime(String name , int id)
    {
        super(name, id);
    }
    float salary()
    {
        return fixed;
    }
}
class parttime extends emp{
    int hour ;
    float rate;
    parttime(String name , int id , int h , float r)
    {
        super(name, id);
        this.hour = h;
        this.rate = r;
    }
    float salary()
    {
        return (hour * rate);
    }
}
class intern extends emp{
    float stipend;
    intern(String name , int id , float s)
    {
        super(name, id);
        this.stipend = s;
    }
    float salary()
    {
        return stipend;
    }
}
public class Prac5_2 {
    public static void main(String[] args) {
        emp[] e = {new fulltime("hardi", 101) ,
                    new parttime("monica", 102, 5, 3000),
                    new intern("tia", 103, 6000)
        };

        float total = 0.0f;
        for(int i = 0 ; i < 3 ; i++)
        {
            System.out.println("The salary is : " + e[i].salary());
            total += e[i].salary();
        }
        System.out.println("The total salary is :" + total);

        if(e[2] instanceof emp)
        {
            System.out.println(e[2].name + " is instance of the main class");
        }
        else{
            System.out.println(e[2].name + " is  not an instance of the main class");
        }
        
    }
}
