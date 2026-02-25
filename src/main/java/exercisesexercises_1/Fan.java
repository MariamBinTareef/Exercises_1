
package exercisesexercises_1;


public class Fan {
   
    private int speed;
    private boolean on; 
    private double radius; 
    String color;
    
    public static final int SLOW = 1;
    public static final int MEDIUM = 2;
    public static final int FAST = 3;

    public Fan() {
        this.speed = SLOW;
        this.on = false;
        this.radius = 5;
        this.color = "blue";
    }

    public Fan(int speed, double radius, String color, boolean on) {
        this.speed = speed;
        this.radius = radius;
        this.color = color;
        this.on = on;
    }


    //------------------
    //Getters:
    
    public int getSpeed() {
        return speed;
    }

    public boolean isOn() {
        return on;
    }

    public double getRadius() {
        return radius;
    }

    public String getColor() {
        return color;
    }

    //------------------
    //Setters:
    
    public void setSpeed(int spead) {
        this.speed = speed;
    }

    public void setOn(boolean on) {
        this.on = on;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public void setColor(String color) {
        this.color = color;
    }

    //------------------
    //ToString Method:

    @Override
    public String toString() {
        if (isOn())
            return "Fan{" + "speed=" + speed + ", radius=" + radius + ", color=" + color + '}';
        else
            return "Fan{" + ", radius=" + radius + ", color=" + color +", Fan is Off "+ '}';
    }
    
}
