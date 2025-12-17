
package data;
public class Robot {
	private int batterylevel;
	private String name;
    private boolean isActive = false;
         public Robot() {
    }
      public Robot(String name, int batterylevel) {
        this.batterylevel = batterylevel;
        this.name = name;
    }
	public int getBatterylevel() {
		return batterylevel;
        
	
    }
    public void activate() {
        isActive = true;
        System.out.println("Robot has been activated");
    }
    public void moveForward() {
        System.out.println("Robot is moving");
        
    }
    public void recharge(int recharge) {
        batterylevel = batterylevel + recharge;
        
    }
    public int checkBatteryLevel() {
        return batterylevel;
        
    }
    
	public void setBatterylevel(int batterylevel) {
		this.batterylevel = batterylevel;
	}
    public String getName() {
        return name;
    }
    public boolean isActive() {
        return isActive;
    }
	public void setbatterylevel(String batterylevel) {
		try {
			this.batterylevel = Integer.parseInt(batterylevel);
		}
		catch(NumberFormatException e) {
			
		}
	}
	
	public void setname(String name) {
		this.name = name;
	}
    public String getname() {
		return name;
	}
	public boolean getisActive() {
		return isActive;
	}
    	public void setisActive(boolean isActive) {
		this.isActive = isActive;
	}
	public Robot(String name) {
        this.name = name;
    }

	public String toString() {
		return this.batterylevel+": "+this.name;
		
	}
}
