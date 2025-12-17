package data;

public class Kulkuneuvo {
	private float hinta;
	private String vari;
	private int maksimiNopeus;
    private int nopeus;
	
	public void setNopeus(int nopeus) {
        this.nopeus = nopeus;
    }
    public int getNopeus() {
        return nopeus;
    }
     public void kiihdyta(int maara) {
        this.nopeus += maara;
     }
      public void hidasta(int maara) {
        this.nopeus -= maara;
      }
    @Override
    public String toString() {
        return "Kulkuneuvo [hinta=" + hinta + ", vari=" + vari + ", maksimiNopeus=" + maksimiNopeus + "]" + nopeus;
    }
    public Kulkuneuvo(float hinta, String vari, int maksimiNopeus) {
        this.hinta = hinta;
        this.vari = vari;
        this.maksimiNopeus = maksimiNopeus;
        this.nopeus = 0;
    }
    public float getHinta() {
		return hinta;
	}
	public void setHinta(float hinta) {
		this.hinta = hinta;
	}
	public String getVari() {
		return vari;
	}
	public void setVari(String vari) {
		this.vari = vari;
	}
	public int getMaksimiNopeus() {
		return maksimiNopeus;
	}
	public void setMaksimiNopeus(int maksimiNopeus) {
		this.maksimiNopeus = maksimiNopeus;
	}
    
}