abstract class shape{
    abstract float area();
}
class circle extends shape{
    float radius;
    circle(float r){
        radius = r;
    }
    float area()
    {
        float ans = (float)(3.14 * radius * radius);
        return ans;
    }
}
class rec extends shape{
    float a;
    float b;
    rec(float a , float b)
    {
        this.a = a;
        this.b = b;
    }
    float area()
    {
        float ans = (float)(a*b);
        return ans;
    }
}
class tri extends shape{
    float base;
    float height;
    tri(float b , float h)
    {
        base = b;
        height = h;
    }
    float area()
    {
        float ans = (float)(0.5 * base *height);
        return ans;
    }
}
public class Prac5_1 {
    public static void main(String[] args) {
        shape[] s = {new circle(12),
            new rec(12,12), new tri(12,12)
        };
        float max = 0.0f;

        for(int i = 0 ; i < 3 ; i++)
            {
                System.out.println("The area : " + s[i].area());
                if(s[i].area() > max)
                {
                    max = s[i].area();
                }
            } 

        System.out.println("The maximum area is : " + max);

        
    }
}
