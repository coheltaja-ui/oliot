package data;

public class Tyokalu {
    private int hinta;
     private String materiaali;
    public void setHinta(int hinta) {
        this.hinta = hinta;
    }
    public void setMateriaali(String materiaali) {
        this.materiaali = materiaali;
    }
    public int getHinta() {
        return hinta;
    }
    public String getMateriaali() {
        return materiaali;
    }
    public String toString() {
    return "Hinta: " + hinta + "e" + ", Materiaali: " + materiaali;
    
}

}
