import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner skanneri = new Scanner(System.in);
        mopo mopo1 = new mopo();

mopotiedot(mopo1, skanneri);
tulosta(mopo1);

System.out.print("Mopon id? ");
int id = Integer.parseInt(skanneri.nextLine());

System.out.print("Mopon merkki? ");
String merkki = skanneri.nextLine();

System.out.print("Mopon malli? ");
String malli = skanneri.nextLine();
mopo mopo2 = new mopo(id, merkki, malli);

tulosta(mopo2);

mopo mopo3 = new mopo(id, merkki, malli);
mopotiedot(mopo3, skanneri);
tulosta(mopo3);

mopo mopo4 = new mopo(id, merkki, malli);
mopontekija(mopo4);
tulosta(mopo4);

    }

    public static void mopotiedot(mopo mopo, Scanner skanneri) {
        System.out.print("Mopon id? ");
        mopo.setId(Integer.parseInt(skanneri.nextLine()));
        System.out.print("Mopon merkki? ");
        mopo.setMerkki(skanneri.nextLine());
        System.out.print("Mopon malli? ");
        mopo.setMalli(skanneri.nextLine());
    
}
    public static void tulosta(mopo mopo) {
         System.out.println();
        System.out.println("mopon id " + mopo.getId());
        System.out.println(mopo.getMerkki());
        System.out.println(mopo.getMalli());
          System.out.println();
    }
    public static void mopontekija(mopo mopo) {
    mopo.setId(100);
    mopo.setMerkki("Yamaha");
    mopo.setMalli("T-70");

}
}