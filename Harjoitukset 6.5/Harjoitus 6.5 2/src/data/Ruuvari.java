package data;

public class Ruuvari extends Tyokalu {
    private String tyyppi;

    public void setTyyppi(String tyyppi) {
        this.tyyppi = tyyppi;
    }

    public String getTyyppi() {
        return tyyppi;
    }
    public String toString() {
    return super.toString() + ", Tyyppi: " + tyyppi;
}

}
