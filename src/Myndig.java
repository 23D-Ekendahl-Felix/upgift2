import java.util.Scanner;

public class Myndig {
    public static void main(String[] args) throws Exception {
        Scanner tb = new Scanner(System.in);
        int age=0;

        while (true) {
            System.out.print("Ange din ålder");

            // 
            try{
                age = tb.nextInt();
                break;
            }
            catch(Exception e){
                System.out.println("Använd siffror ex:123");
                tb.nextLine();
                continue;
            }
            
        }

        int b_y = 2025-age;
        System.out.println();

        if (age >= 18){
            System.out.println("Du är myndig");
        }
        else{
            System.out.println("Ej myndig");
        }

        for (int i = 0; i > -10; i=i-3) {
            System.out.println("varv "+i);
        }
        boolean fortsätta=true;
        while(fortsätta)
        {
            System.out.print("Vill du fortsätta (true/false)");
            fortsätta=tb.nextBoolean();
        }

    }
}
