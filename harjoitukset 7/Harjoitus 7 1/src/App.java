import java.util.ArrayList;
import java.util.Scanner;

import data.*;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
       ArrayList<Mopo> lista=new ArrayList<>();
       Mopo a=new Mopo(500,"sininen",200, "Sachs","enduro");
       lista.add(a);
       Mopo b=new Mopo(800, "punainen", 150, "Solifer","pappa");
               while (true) {
            System.out.println(b.getNopeus());
            System.out.println("h=Hidasta");
            System.out.println("k=Kiihdytä");
            System.out.println("ei=Lopeta");
            System.out.print("Valinta: ");
            String valinta = sc.nextLine().trim().toLowerCase();

            if (valinta.equals("ei")) {
                System.out.println("loppu");
                break;
            }

            if (valinta.equals("k")) {
                System.out.print("Paljonko kiihdytetään? ");
                int maara = Integer.parseInt(sc.nextLine());
                b.kiihdyta(maara);
                System.out.println(b);
            } 
            else if (valinta.equals("h")) {
                System.out.print("Paljonko hidastetaan? ");
                int maara = Integer.parseInt(sc.nextLine());
                b.hidasta(maara);
                System.out.println(b);
            } 
            else {
                System.out.println("errori");
                continue;
            }
        }
       lista.add(b);
      for (Mopo m : lista) {
           System.out.println(m);
       }
       
    }
}
