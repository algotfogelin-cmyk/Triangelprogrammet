import geometry.*;
public class Main {
    public static void main(String[] args){
        Point pointOne = new Point(0.0, 1.0);
        Point pointTwo = new Point(1.0, 0.0);
        Point pointThree = new Point(0.0, 0.0);
        Point pointFour = new Point(2.0, 3.0);
        Line lineOne = new Line(pointOne, pointTwo);
        Line lineTwo = new Line(pointThree, pointFour);
        RightAngledTriangle rightAngled = new RightAngledTriangle(pointThree, 10.0,1.0);
        IsoscelesTriangle isco = new IsoscelesTriangle(pointOne, 2.0, 10.0);
        pointOne.move(1.0,0.0);
        System.out.println((rightAngled.getAngles()[2]));
        System.out.println(isco);
    }
}
