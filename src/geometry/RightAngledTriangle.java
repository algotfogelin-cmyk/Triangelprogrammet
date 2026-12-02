package geometry;

public class RightAngledTriangle extends Triangle {
    public RightAngledTriangle(Point rightAngledCorner, double length1, double length2){
        this.point1 = new Point (rightAngledCorner.getX(), rightAngledCorner.getY());
        this.point2 = new Point (rightAngledCorner.getX() + length1, rightAngledCorner.getY());
        this.point3 = new Point (rightAngledCorner.getX(), rightAngledCorner.getY()+length2);
        this.createLines();
    }
    public double[] getAngles(){
        double[] angles = new double[3];
        angles[0]=(this.line1.angleBetweenLines(this.line3));
        angles[1]=(this.line2.angleBetweenLines(this.line1));
        angles[2]=(this.line3.angleBetweenLines(this.line2));
        return angles;
    }
}
