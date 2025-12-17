import java.util.Scanner;
import java.util.ArrayList;
import data.Kala;

public class App {
    public static void main(String[] args) throws Exception {
		Scanner sc=new Scanner(System.in);
//....jotain koodia mahdollisesti//
	ArrayList<Kala> lista=new ArrayList<>();
	char lisaaUusi='e';
	do{
		Kala k=new Kala(); //Luodaan uusi Kala-olio
		kysyKalanTiedot(k, sc);//Kysytään sille tiedot aliohjelmassa (aliohjelman toteutus tehtävänä)
		lista.add(k); //Lisätään uusi olio ArrayList:iin
		lisaaUusi=lisataankoUusiKala();//Kysytään käyttäjältä, haluaako lisätä uuden kalan
	}while(lisaaUusi=='k');
	tulostaKalat(lista);
	
//.....jotain koodia mahdollisesti//

}//End of main

public static char lisataankoUusiKala(){
	Scanner sc=new Scanner(System.in);
	System.out.print("Lisätäänkö uusi kala? (k/e) ");
	String s=sc.nextLine();
	try{
		return s.charAt(0); //Jos käyttäjä antaa tyhjän, aiheuttaa s.charAt(0) poikkeuksen
	}
	catch(IndexOutOfBoundsException e){
		return 'e';
	}
}
	 public static void kysyKalanTiedot(Kala Kala, Scanner sc) {
        System.out.print("Kalan id? ");
        Kala.setId(Integer.parseInt(sc.nextLine()));
        System.out.print("Kalan paino? ");
        Kala.setPaino(sc.nextLine());
        System.out.print("Kalan laji? ");
        Kala.setLaji(sc.nextLine());
	}


	private static void tulostaKalat(ArrayList<Kala> lista) {
		
		for (int i = 0; i < lista.size(); i++) {
			Kala k = lista.get(i);
			System.out.println(k);
		}



} 	
}
    

