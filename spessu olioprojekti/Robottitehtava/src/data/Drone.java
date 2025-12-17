package data;

public class Drone extends Robot{
    private int altitude;
    private boolean flying = false;
    public void setAltitude(int altitude) {
        this.altitude = altitude;
    }
    public void setFlying(boolean flying) {
        this.flying = flying;
    }
    public int getAltitude() {
        return altitude;
    }
    public boolean isFlying() {
        return flying;
    }
    
      public Drone(String name, int altitude) {
        super(name);
        this.altitude = altitude;
}
public void takeOff() {
    flying = true;
        System.out.println("drone is flying");
}
public void land() {
    flying = false;
        System.out.println("drone has landed");
        

}
}