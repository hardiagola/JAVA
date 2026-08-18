class Thermostat
{
    private String location;
    private int temp;
    private static final int min = 16;
    private static final int max = 30;
    private static int activeCount = 0;
     Thermostat(String l , int s_temp)
    {
        this.location = l;
        if(s_temp >= min && s_temp <= max)
        {
            this.temp = s_temp;
        }
        else{
            this.temp = 22;
        }
        
    }
     Thermostat(String l)
    {
        this.location = l;
        this.temp = 22;
    }
    void raise()
    {
        if(temp < max )
        {
            temp++;
        }
        else{
            System.out.println("Already at maximum (30)");
        }
        activeCount++;
    }
    void low()
    {
        if(temp > min)
        {
            temp--;
        }
        else{
            System.out.println("Already at minimum (16)");
        }
        activeCount++;
    }
    int get_temp()
    {
        return temp;
    }
    static int get_cnt()
    {
        return activeCount;
    }
}

class Prac1_2 {
    public static void main(String[] args) {
        Thermostat t1 = new Thermostat("Ahmedabad" , 16);
        Thermostat t2 = new Thermostat("Rajkot");

        for(int i = 0 ; i < 10 ; i++ )
        {
            t1.raise();
            System.out.println(t1.get_temp());
        }
         for(int i = 0 ; i < 20 ; i++ )
        {
            t1.low();
            System.out.println(t1.get_temp());
        }

        System.out.println("Active count : " + Thermostat.get_cnt());


    }
}
