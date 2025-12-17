
package data;

public class Mopo extends Kulkuneuvo{
	private String moottorimerkki;
    private String tyyppi;

    public String getMoottorimerkki() {
        return moottorimerkki;
    }
    public void setMoottorimerkki(String moottorimerkki) {
        this.moottorimerkki = moottorimerkki;
    }
    public String getTyyppi() {
        return tyyppi;
    }
    public void setTyyppi(String tyyppi) {
        this.tyyppi = tyyppi;
    }
    @Override
    public String toString() {
        return "Mopo [moottorimerkki=" + moottorimerkki + ", tyyppi=" + tyyppi + ", getHinta()=" + getHinta()
                + ", getVari()=" + getVari() + ", getMaksimiNopeus()=" + getMaksimiNopeus() + "]" + "mopon nopeus on " + getNopeus();
    }
     public Mopo(float hinta, String vari, int maksimiNopeus,
    String moottorimerkki, String tyyppi) {
        super(hinta, vari, maksimiNopeus);
        this.moottorimerkki = moottorimerkki;
        this.tyyppi = tyyppi;
    }
    

}