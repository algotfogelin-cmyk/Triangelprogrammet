package geometry;

public class Line implements Printable{
    private Point pointOne;
    private Point pointTwo;
    public Line(Point p1, Point p2){
        this.pointOne = p1;
        this.pointTwo = p2;
    }
    private static double dot(Line l1, Line l2){
        Line stanl1 = standardise(l1);
        Line stanl2 = standardise(l2);
        return stanl1.pointTwo.getX() * stanl2.pointTwo.getX() + stanl1.pointTwo.getY() * stanl2.pointTwo.getY();
    }
    public double length(){
        double difX = this.pointOne.getX() - this.pointTwo.getX();
        double difY = this.pointOne.getY() - this.pointTwo.getY();
        return Math.sqrt(Math.pow(difX, 2) + Math.pow(difY, 2));
    }
    public void scale(double scale){
        this.pointOne.multiply(scale);
        this.pointTwo.multiply(scale);
    }
    public static Line standardise(Line l1){ // Makes the line into a vector with length 1 at the same angle.
        double x = l1.pointOne.getX()-l1.pointTwo.getX();
        double y = l1.pointOne.getY()-l1.pointTwo.getY();
        y /= l1.length();
        x /= l1.length();
        return new Line(new Point(0,0), new Point(x, y));
    }

    public boolean isParallel(Line line){
        Line k1 = standardise(this);
        Line k2 = standardise(line);
        double dot = dot(k1, k2);
        return (dot < 1.000005) && (dot > 0.999995) || (dot > -1.000005) && (dot < -0.999995);
    }
    @Override
    public String toString() {
        return (this.pointOne.toString()) +", "+ (this.pointTwo.toString()) ;
    }
    public double angleBetweenLines(Line otherLine){
        Line l1 = standardise(this);
        Line l2 = standardise(otherLine);
        double dot =  dot(l1, l2);
        double angle = Math.toDegrees(Math.acos(dot));
        if (angle > 90){
            angle = 180-angle;
        }
        return angle;
    }


    public Point getPointOne() {
        return pointOne;
    }

    public Point getPointTwo() {
        return pointTwo;
    }
}