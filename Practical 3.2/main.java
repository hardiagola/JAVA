import java.util.Scanner;
class LicenceException extends Exception{
    LicenceException(String messeage){
    super(messeage);
}
    
}
public class main{
    public static void Main(String[] arg){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter age:");
        int age =sc.nextInt();
         try{
            if(age<18)
            {
                throw new LicenceException("you are not aligible for licence");
            }
            else if(age>60)
            {
                throw new LicenceException("you are not aligible for licence");
            }
            else
            {
                throw new LicenceException("you are  aligible for licence");
            }
        
            
            catch (LicenceException e)
            {
                    System.out.println(e.getMessage());
            }
    
            sc.close();
         
         }
}
