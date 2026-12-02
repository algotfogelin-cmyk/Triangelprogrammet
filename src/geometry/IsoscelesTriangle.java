package geometry;

public class IsoscelesTriangle extends Triangle{
    public IsoscelesTriangle(Point leftPoint, double width, double height){
        this.point1 = new Point(leftPoint.getX(), leftPoint.getY());
        this.point2 = new Point(leftPoint.getX() + width, leftPoint.getY());
        this.point3 = new Point(leftPoint.getX() + width/2, leftPoint.getY()+height);
        this.createLines();
    }
    @Override
    public String toString(){
        return super.toString()+ ", with base angles: " + String.valueOf(this.line1.angleBetweenLines(this.line2));
    }
}
