package data;

public class Lasta extends Tyokalu {
     private int leveys;

    public void setLeveys(int leveys) {
        this.leveys = leveys;
    }

    public int getLeveys() {
        return leveys;
    }
    public String toString() {
    return super.toString() + ", Leveys: " + leveys;
}

}
