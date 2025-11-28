package CSCI1933P1;
import java.awt.Color;
public class Rectangle {
    private double x_pos; //look over the related problem
    private double y_pos;
    private double width;
    private double height;
    private Color Color;
//    double area;
//    double perimeter;
    public Rectangle (double x_pos, double y_pos, double width, double height){
        // unfinished
        this.x_pos=x_pos;
        this.y_pos=y_pos;
        this.width=width;
        this.height=height;
    }
    public double calculatePerimeter(){
        double perimeter;
        perimeter=2*(width+height); //formula
        return perimeter;
    }
    public double calculateArea(){
        double area;
        area=width*height;
        return area;
    }
    public void setColor(Color Color){
        this.Color=Color;
    }
    public void setpos (double x_pos, double y_pos){
        this.x_pos=x_pos;
        this.y_pos=y_pos;
    }
    public void setHeight(double height){
        this.height=height;
    }
    public void setWidth(double width){
        this.width=width;
    }
    public Color getColor(){
        return Color;
    }
    public double getXPos(){
        return x_pos;
    }
    public double getYPos(){
        return y_pos;
    }
    public double getWidth(){
        return width;
    }
}
