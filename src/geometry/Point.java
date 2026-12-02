package geometry;

public class Point implements Printable{
    private double x;
    private double y;
    public Point(double posX, double posY){
        this.x = posX;
        this.y = posY;
    }
    public void move(double moveX, double moveY){
        this.x += moveX;
        this.y += moveY;
    }
    public void multiply(double num){
        this.x *= num;
        this.y *= num;
    }

    @Override
    public String toString() {
        return "(" + String.valueOf(this.x) +", "+ String.valueOf(this.y) + ")";
    }

    public double getDistance(){
        return Math.sqrt(Math.pow(this.x, 2) + Math.pow(this.y, 2));
    }

    public double getY() {
        return y;
    }

    public double getX() {
        return x;
    }
}
