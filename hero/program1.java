import java.util.Scanner;

public class program1 {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
       
        System.out.println("Enter login hour : ");
        int login_hour = sc.nextInt();
        
        System.out.println("Enter Login Minute : ");
        int login_min = sc.nextInt();

        System.out.println("Enter logout Hour : ");
        int logout_hour = sc.nextInt();

        System.out.println("Enter logout Minute : ");
        int logout_min = sc.nextInt();

        int logintime = (login_hour * 60) + login_min;
        int logouttime = (logout_hour * 60 ) + logout_min;

        int Totalmins = logintime - logouttime;

        if(Totalmins < 0)
        {
            Totalmins += 12 *60;
        }

        int hours = Totalmins /60;
        int Minutes = Totalmins% 60;

        System.out.println("Total Working hours : " + hours + " and Minutes : " + Minutes);
    }
    
}
