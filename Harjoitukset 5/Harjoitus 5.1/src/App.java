import java.util.Scanner;
import data.Kala;

public class App {

	public static void main(String[] args) {
		Scanner skanneri = new Scanner(System.in);
		
		Kala [] taulu=new Kala[3];
	
		for (int i=0;i<taulu.length;i++){
	taulu[i]=new Kala();
	kalatiedot(taulu[i], skanneri);
}
		tulostaKalat(taulu);
	}

	private static void tulostaKalat(Kala[] taulu) {
		
		for (int i=0;i<taulu.length;i++) {
			System.out.println(taulu[i]);
		}
	}

    public static void kalatiedot(Kala Kala, Scanner skanneri) {
        System.out.print("Kalan id? ");
        Kala.setId(Integer.parseInt(skanneri.nextLine()));
        System.out.print("Kalan paino? ");
        Kala.setPaino(skanneri.nextLine());
        System.out.print("Kalan laji? ");
        Kala.setLaji(skanneri.nextLine());
	}

}