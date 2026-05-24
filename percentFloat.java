
import java.util.Scanner;

public class percentFloat {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter English marks: ");
        float e = sc.nextFloat();

        System.out.print("Enter Maths marks: ");
        float m = sc.nextFloat();

        System.out.print("Enter Science marks: ");
        float s = sc.nextFloat();

        System.out.print("Enter Marathi marks: ");
        float mar = sc.nextFloat();

        System.out.print("Enter Hindi marks: ");
        float h = sc.nextFloat();

        double perc = ((e+m+s+mar+h)/500)*100;

        System.out.print("Percentage of your marks is: ");
        System.out.print(perc);


        sc.close();
    }
    
}
