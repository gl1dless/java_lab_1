import java.util.Scanner;
import static java.lang.Math.*;
public class Main
{
    public static void main(String[] args) {
        int x, y;
        Scanner sc = new Scanner(System.in);
        System.out.println("entex x:");
        x = sc.nextInt();
        System.out.println("\nenter y:");
        y = sc.nextInt();
        double d = 0;
        if(x*y>100) {
            d = 2*(pow(x,2));
        }
        System.out.println("1: " + d);

        //next
        d = pow(min(x, y), 8);

        System.out.println("2: " + d);

        //next
        int f = 0;
        int v = 0;
        if(x <= -3){
            System.out.println("v = " + (pow(x,3)+1));
            System.out.println("f = " + exp(x+1));
        } else if (x >= -3 && x <= 0) {
            System.out.println("v = " + (1+pow(2, tan(x))));
            System.out.println("f = " + pow(x, 4));
        } else if (x > 0) {
            System.out.println("v = " + pow(atan(x), 2));
            System.out.println("f = " + pow(tan(x), 0.2));
        }

    }
}
