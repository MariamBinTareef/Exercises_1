
package exercisesexercises_1;


public class Rectangle {
        
    private double width;
    private double height;
    
    //-------------------
    //Constructors:
    
    public Rectangle() {
        this.width = 1.0;
        this.height = 1.0; 
    }
    
    public Rectangle(double widgth, double height) {
        this.width = widgth;
        this.height = height;
    }
    
    //-------------------
    //Getters And Setters:
   
    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }
    
    //-------------------
    //Methods:
    
    public double getArea() {
        return height*width;
    }
    
    public double getPerimeter() {
        return (2*height)+(2*width);
    }
    
    //-------------------
    //ToString:
    
    @Override
    public String toString() {
        return "Rectangle{" + "widgth=" + width 
                + ", height=" + height 
                + ", Area=" + getArea() 
                + ", Perimeter=" + getPerimeter() 
                + '}';
    }
    
    
}
