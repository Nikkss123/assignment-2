package ASSIGNMENT2;
//Base class
class Point {
 protected int x, y;

 // Default constructor
 public Point() {
     this.x = 0;
     this.y = 0;
 }

 // Parameterized constructor
 public Point(int x, int y) {
     this.x = x;
     this.y = y;
 }

 // Display method
 public void display() {
     System.out.println("Point Coordinates: (" + x + ", " + y + ")");
 }
}

//Subclass with additional color property
class ColorPoint extends Point {
 private String color;

 // Default constructor
 public ColorPoint() {
     super();
     this.color = "Black";  // default color
 }

 // Parameterized constructor
 public ColorPoint(int x, int y, String color) {
     super(x, y);
     this.color = color;
 }

 // Display method
 @Override
 public void display() {
     System.out.println("ColorPoint Coordinates: (" + x + ", " + y + "), Color: " + color);
 }
}

//Subclass with additional z coordinate
class Point3D extends Point {
 private int z;

 // Default constructor
 public Point3D() {
     super();
     this.z = 0;
 }

 // Parameterized constructor
 public Point3D(int x, int y, int z) {
     super(x, y);
     this.z = z;
 }

 // Display method
 @Override
 public void display() {
     System.out.println("Point3D Coordinates: (" + x + ", " + y + ", " + z + ")");
 }
}

//Main class to test the implementation
public class PointTest {
 public static void main(String[] args) {
     Point p1 = new Point(2, 3);
     ColorPoint cp1 = new ColorPoint(5, 7, "Red");
     Point3D p3d = new Point3D(1, 4, 9);

     p1.display();
     cp1.display();
     p3d.display();
 }
}

