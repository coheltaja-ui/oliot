package data;

public class Viila {
	private int id;
	private String valmistaja;
	private int karkeus;
         public Viila() {
    }
      public Viila(int id, int karkeus, String valmistaja) {
        this.id = id;
        this.valmistaja = valmistaja;
        this.karkeus = karkeus;
    }
	public int getId() {
		return id;
	
    }
	public void setId(int id) {
		this.id = id;
	}
	public void setId(String id) {
		try {
			this.id = Integer.parseInt(id);
		}
		catch(NumberFormatException e) {
			
		}
	}
	public String getvalmistaja() {
		return valmistaja;
	}
	public void setvalmistaja(String valmistaja) {
		this.valmistaja = valmistaja;
	}
	public int getkarkeus() {
		return karkeus;
	}
    	public void setkarkeus(int karkeus) {
		this.karkeus = karkeus;
	}
	

	public void setkarkeus(String karkeus) {
		try {
			this.karkeus=(Integer.parseInt(karkeus));
		}
		catch(NumberFormatException e) {
		}
	}
	

	public String toString() {
		return this.id+": "+this.valmistaja+" "+this.karkeus;
		
	}
}