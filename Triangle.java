package CSCI1933P1;
import java.awt.Color;
public class Triangle {
    private double x_pos;
    private double y_pos;
    private double width;
    private double height;
    private Color Color;
    private double side;
    public Triangle (double x_pos, double y_pos, double width, double height){
        // unfinished
        this.x_pos=x_pos;
        this.y_pos=y_pos;
        this.width=width;
        this.height=height;
    }
    public double calculatePerimeterz(){
        side=Math.sqrt(Math.pow((width/2),2)+Math.pow(height,2)); //sets side length
        double perimeter=(2*side)+width; //perimeter formula //check this over later to make sure the formula is correct.
        return perimeter;
    }
    public double calculateArea(){
        double area=0.5*(width*side); //area formulaa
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
    public double getHeight(){
        return height;
    }
    public double getWidth(){
        return width;
    }
}

//When thinking about the reduction formula for fractals think abou tit as having each fractical be reduce by half every time.