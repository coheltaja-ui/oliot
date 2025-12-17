import data.Ruuvari;
import data.Tyokalu;

import java.util.ArrayList;

import data.Lasta;
public class Kalukaappi {
    public static void main(String[] args) throws Exception {
    Ruuvari Ruuvari1=new Ruuvari();
        Ruuvari1.setHinta(3);
		Ruuvari1.setMateriaali("muovi");
		Ruuvari1.setTyyppi("taltta");
        Ruuvari Ruuvari2=new Ruuvari();
        Ruuvari2.setHinta(5);
		Ruuvari2.setMateriaali("teräs");
		Ruuvari2.setTyyppi("risti");
        Lasta Lasta1=new Lasta();
        Lasta1.setHinta(10);
		Lasta1.setMateriaali("kulta");
		Lasta1.setLeveys(15);
        Lasta Lasta2=new Lasta();
        Lasta2.setHinta(12);
		Lasta2.setMateriaali("hopea");
		Lasta2.setLeveys(20);

        ArrayList<Tyokalu> lista=new ArrayList<>();
        lista.add(Ruuvari1);
        lista.add(Ruuvari2);
        lista.add(Lasta1);
        lista.add(Lasta2);
        
        for (Tyokalu a : lista) {
        System.out.println(a);
}
    }
}
