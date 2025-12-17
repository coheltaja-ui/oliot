
import data.Viila;

public class App {

	public static void main(String[] args) {
        String testi = "800";

		Viila [] taulu=new Viila[4];
		taulu[0]=new Viila();

		taulu[1]=new Viila(101,800,"Bacho" );

		
		taulu[2]=new Viila();
		taulu[2].setId(102);
		taulu[2].setkarkeus(200);
		taulu[2].setvalmistaja("Humbuk");

        taulu[3]=new Viila();
		taulu[3].setId(testi);
		taulu[3].setkarkeus(testi);
		taulu[3].setvalmistaja(testi);
		
		tulostaViilat(taulu);
	}

	private static void tulostaViilat(Viila[] taulu) {
		
		for (int i=0;i<taulu.length;i++) {
			System.out.println(taulu[i]);
		}
	}

}