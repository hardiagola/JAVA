import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Scanner;
class  Prac4_1 {
    public static void main(String[] args) {
        
        System.out.println("Enter a password to check its strength: ");
        Scanner sc = new Scanner(System.in);
        String input = sc.next();

        int cnt = 0;

        int l = input.length();

        Pattern p2 = Pattern.compile(".*[A-Z].*");
        Matcher m2 = p2.matcher(input);

        Pattern p3 = Pattern.compile(".*\\d.*");
        Matcher m3 = p3.matcher(input);

        Pattern p4 = Pattern.compile(".*[!@#$%^&*()_+\\-=\\[\\]{};':\",.<>/?].*");
        Matcher m4 = p4.matcher(input);

        if(l >= 8)
        {
            cnt++;
            System.out.println("Length check = passed");
        }
        if(m2.matches())
        {
            cnt++;
            System.out.println("Uppercase check = passed");
        }
        if(m3.matches())
        {
            cnt++;
            System.out.println("Digit check = passed");
        }
        if(m4.matches())
        {
            cnt++;
            System.out.println("Special character check = passed");
        }

        if(cnt == 0 || cnt == 1)
        {
            System.out.println(input + "-> Weak");
        }
        else if (cnt == 2 || cnt ==3)
        {
            System.out.println(input + "-> Medium");
        }
        else
        {
            System.out.println(input + "-> Strong");
        }


    }
}
