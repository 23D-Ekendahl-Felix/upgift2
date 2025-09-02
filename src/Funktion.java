import java.util.Scanner;

public class Funktion {

       public static void main(String[] args) throws Exception {
            Scanner tb = new Scanner(System.in);
            System.out.print("Ange radie:");
            double radie = tb.nextDouble();
            double svar=  omkrets_cirkel(radie);
            System.out.println("Omkretsen är "+svar);
       }

       public static double omkrets_cirkel(double radie )
       {
            double omkrets = 2* Math.PI*radie;
            return omkrets;
       }


}

