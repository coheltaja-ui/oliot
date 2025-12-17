public class mopo {
    private int id;
    private String merkki;
    private String malli;

    public mopo(int id, String merkki, String malli) {
    this.id = id;
    this.merkki = merkki;
    this.malli = malli;
}

    public mopo() {
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMerkki() {
        return merkki;
    }

    public void setMerkki(String merkki) {
        this.merkki = merkki;
    }

    public String getMalli() {
        return malli;
    }

    public void setMalli(String malli) {
        this.malli = malli;
    }
}