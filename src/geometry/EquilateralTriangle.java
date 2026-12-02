package geometry;

public class EquilateralTriangle extends Triangle{
    public EquilateralTriangle(Point leftPoint, double length){
        this.point1 = new Point(leftPoint.getX(), leftPoint.getY());
        this.point2 = new Point(leftPoint.getX() + length, leftPoint.getY());
        this.point3 = new Point(leftPoint.getX() + length/2, leftPoint.getY()+0.86602540378*length);
        createLines();
    }
}
