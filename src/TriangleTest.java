import geometry.*;
public class TriangleTest {
    public static void main(String[] args){
        Point testPoint1 = new Point(3,4);
        Point testPoint2 = new Point(-3,-4);
        System.out.println("Testing Point:");
        System.out.println("Testing distance to origin:");
        System.out.println(5==testPoint1.getDistance());
        System.out.println(5==testPoint2.getDistance());
        testPoint1.move(3,3);
        testPoint2.move(-3,-3);
        System.out.println("Testing move function:");
        System.out.println(testPoint1.getX()==6 && testPoint1.getY() == 7);
        System.out.println(testPoint2.getX()==-6 && testPoint2.getY()==-7);

        System.out.println("Testing Line:");
        Point linePoint1 = new Point(-1,-1);
        Point linePoint2 = new Point(2,2);
        Line testLine = new Line(linePoint1,linePoint2);
        System.out.println("Testing length:");
        double smallOffset = testLine.length() - Math.sqrt(18);
        System.out.println(smallOffset < 0.005 && smallOffset > -0.005);
        System.out.println("Testing scale:");
        testLine.scale(2);
        double scaledOffset = testLine.length() - Math.sqrt(72);
        System.out.println(scaledOffset < 0.005 && scaledOffset > -0.005);
        System.out.println("Testing parallellism:");

        Line parallellLine = new Line(new Point(0,0), new Point(3,3));
        Line notParallellLine = new Line(new Point(0,0), new Point(5,0));
        System.out.println(parallellLine.isParallel(testLine));
        System.out.println(!(notParallellLine.isParallel(testLine)));

        System.out.println("Testing triangles:");
        System.out.println("Testing toString and points:");
        RightAngledTriangle testRightAngled = new RightAngledTriangle(new Point(1,1),3,4);
        System.out.println(testRightAngled.toString().equals("(1.0, 1.0)(4.0, 1.0)(1.0, 5.0)"));
        System.out.println("Testing area and circumference:");
        System.out.println(testRightAngled.area() < 6.000005 && testRightAngled.area() > 5.9999995);
        System.out.println(testRightAngled.circumference() == 12);
        System.out.println("Testing getAngles:");
        for (int i = 0;i<3;i++) {
            System.out.println(testRightAngled.getAngles()[i]==90 || testRightAngled.getAngles()[i]==53.13010235415598 || testRightAngled.getAngles()[i]==36.86989764584402);
        }

    }
}
