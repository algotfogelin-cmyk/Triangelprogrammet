package geometry;

public class ScaleneTriangle extends Triangle {
    public ScaleneTriangle(Point p1, Point p2, Point p3) {
        this.point1 = new Point(p1.getX(), p1.getY());
        this.point2 = new Point(p2.getX(), p2.getY());
        this.point3 = new Point(p3.getX(), p3.getY());
        this.createLines();
        if ((this.line1.length() == this.line2.length() || this.line1.length() == this.line3.length() || this.line2.length() == this.line3.length())){
            this.point1 = new Point(0,0);
            this.point2 = new Point(1,0);
            this.point3 = new Point(2,1);
            this.createLines();
        }
    }
}
