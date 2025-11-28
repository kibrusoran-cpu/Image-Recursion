package CSCI1933P1;
import java.awt.Color;
public class Circle {
    private double x_pos;
    private double y_pos;
    private double radius;
//    private double perimeter;
//    private double area;
    private Color Color;

    public Circle (double x_pos, double y_pos, double radius){
//        double x;
        this.x_pos=x_pos;
//        double y;
        this.y_pos=y_pos;
//        x_pos= x;
//        y_pos= y;
//        radius= radius;
        this.radius=radius;
    }
    public double calculatePerimeter () {
        double perimeter;
        perimeter=2*Math.PI*radius;
        return perimeter;
    }
    public double calculateArea () {
        double area;
        area=Math.PI*(Math.pow(radius,2));
        return area;
    }
    public void setColor (Color Color) {
        this.Color=Color;
    }
    public void setpos (double x, double y){
        this.x_pos=x;
        this.y_pos=y;
    }
    public void setRadius (double radius) {
        this.radius=radius;
    }
    public Color getColor(){
        return Color;
    }
    public double getXpos(){
        return x_pos;
    }
    public double getYpos(){
        return y_pos;
    }
    public double getRadius(){
        return radius;
    }

}
