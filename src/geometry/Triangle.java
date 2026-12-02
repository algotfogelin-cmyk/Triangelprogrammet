package geometry;

public abstract class Triangle implements Printable, HasArea{
    protected Line line1;
    protected Line line2;
    protected Line line3;
    protected Point point1;
    protected Point point2;
    protected Point point3;
    protected Triangle(){
        this.point1 = new Point(0.0,0.0);
        this.point2 = new Point(1.0,1.0);
        this.point3 = new Point(2.0,0.0);
    }
    protected void createLines(){
        this.line1 = new Line(point1, point2);
        this.line2 = new Line(point2, point3);
        this.line3 = new Line(point3, point1);
    }
    public double circumference(){
        return this.line1.length() + this.line2.length() + this.line3.length();
    }

    public double area(){
        return this.line1.length() * this.line2.length() * Math.sin(Math.toRadians(line2.angleBetweenLines(line1)))/2;
    }

    @Override
    public String toString() {
        return point1.toString()+point2.toString()+point3.toString();
    }

    public Line getLine1() {
        return line1;
    }

    public Line getLine2() {
        return line2;
    }

    public Line getLine3() {
        return line3;
    }

    public Point getPoint1() {
        return point1;
    }

    public Point getPoint2() {
        return point2;
    }

    public Point getPoint3() {
        return point3;
    }

    public void setPoint1(Point point1) {
        this.point1 = point1;
    }

    public void setPoint2(Point point2) {
        this.point2 = point2;
    }

    public void setPoint3(Point point3) {
        this.point3 = point3;
    }
}

/*

Definiera även en klass som vi kallar för “Triangle”, den ska innehålla den information som krävs för att definiera en triangel. Klassen ska även minst innehålla följande metoder:
En konstruktor som tar in tre punkter och sparar dessa som instansvariabler. En triangel består av tre punkter.
En metod som beräknar triangelns omkrets.
Metod(er) för att hämta triangelns koordinater för de tre hörnen, samt metod(er) för att ändra värden på triangelns hörns koordinater.
En metod som beräknar triangelns area, ska fungera för alla typer av trianglar (tips se Herons formel).
En metod som tar en annan triangel som inargument och som avgör om den är likformig med vår existerande triangel
En metod som tar en annan triangel som inargument och som avgör om dessa är kongruenta.
En metod som flyttar triangeln i koordinatsystemet. */
