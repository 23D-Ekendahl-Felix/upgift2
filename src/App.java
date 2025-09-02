import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
    Scanner tb = new Scanner(System.in);
    
    String[] rotfrukter = {"morot","potatis","palsternacka","kolkot"};
            System.out.print("Gissa en rotfrukt:");
            String gissa = tb.nextLine();
            System.out.println("Du gissade: "+ gissa);
            boolean ett_rätt=false;
        for (int i = 0; i < rotfrukter.length+1; i++) {

             if (gissa.equals(rotfrukter[i])) {
            System.out.println(gissa+"är rätt");
            ett_rätt=true;
            break;
            }
        }
        if (ett_rätt=false) {
            System.out.println("inge rätt");
        }
    tb.close();



    }
}
