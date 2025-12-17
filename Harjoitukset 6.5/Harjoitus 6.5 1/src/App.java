
import data.*;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        //alkuperäinen
		Sarmio sarmio=new Sarmio();
		sarmio.setKorkeus(3);
		sarmio.setLeveys(4);
		sarmio.setSyvyys(5);
        //1 ei riko koodia, mutta ei myöskään tee mitään muuta kuin luo tyhjän särmiön.
        Sarmio s=new Sarmio();
        s.getPintaAla();
        //2 Tämä toimii, asettaa arvot leveydelle ja korkeudelle ja käyttää getpintaAla funktiota.
        suorakaide sk=new Sarmio();
        sk.setLeveys(5);
        sk.setKorkeus(6);
        int pa=sk.getPintaAla();
        //3 Ei toimi, särmiö on suorakaiteen aliluokka, joten suorakaide ei voi olla särmiö, eikä suorakaiteelle voi hakea särmiölle kuuluvaa syvyys atribuuttia
        Sarmio sp=new suorakaide();
        sp.setSyvyys(5);
		
		System.out.println("Särmiön tilavuus="+sarmio.getTilavuus());
        System.out.println(s);
        System.out.println(pa);
	}
}