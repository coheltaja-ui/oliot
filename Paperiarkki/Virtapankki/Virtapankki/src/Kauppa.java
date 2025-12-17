public class Kauppa {
    public static void main(String[] args) throws Exception {
        Virtapankki virtapankki1=new Virtapankki();
virtapankki1.setPaino(250);
virtapankki1.setVaraus(10000);
virtapankki1.setMerkki("Telofon");
virtapankki1.setleveys(70);
virtapankki1.setkorkeus(120);
virtapankki1.setpaksuus(12);
System.out.println("merkki on " + virtapankki1.getMerkki());
System.out.println(virtapankki1.getPaino());
System.out.println(virtapankki1.getVaraus());
System.out.println(virtapankki1.getleveys());
System.out.println(virtapankki1.getkorkeus());
System.out.println(virtapankki1.getpaksuus());

System.out.println();

System.out.println();



virtapankki1.setPaino(520);
virtapankki1.setVaraus(30000);
virtapankki1.setMerkki("Fenix");
virtapankki1.setleveys(80);
virtapankki1.setkorkeus(140);
virtapankki1.setpaksuus(35);
System.out.println("merkki on " + virtapankki1.getMerkki());
System.out.println(virtapankki1.getPaino());
System.out.println(virtapankki1.getVaraus());
System.out.println(virtapankki1.getleveys());
System.out.println(virtapankki1.getkorkeus());
System.out.println(virtapankki1.getpaksuus());




    }
    }
     class Virtapankki {
	private String merkki;
	private float paino;
	private int varaus;
    private int leveys;
    private int korkeus;
    private int paksuus;
	public void setMerkki(String merkki) {
		this.merkki = merkki;
	}
	public float getPaino() {
		return paino;
	}
	public void setPaino(float paino) {
		this.paino = paino;
	}
	public int getVaraus() {
		return varaus;
	}
	public void setVaraus(int varaus) {
		this.varaus = varaus;
        }
	public int getleveys() {
		return leveys;
	}
	public void setleveys(int leveys) {
		this.leveys = leveys;
        
	}
    
	public int getkorkeus() {
		return korkeus;
	}
	public void setkorkeus(int korkeus) {
		this.korkeus = korkeus;
    }
    
	public int getpaksuus() {
		return paksuus;
	}
	public void setpaksuus(int paksuus) {
		this.paksuus = paksuus;
    }
    public String getMerkki() {
		return merkki;
	}


 

	}



