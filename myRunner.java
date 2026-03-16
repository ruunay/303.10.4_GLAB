public class myRunner {
   public static void main(String[] args) {

       Circle c1 = new Circle(1, 2, 2);
       System.out.println("--- Testing Circle ---");
       System.out.println("Area of Circle: " + c1.getArea());
       System.out.println("Original Coordinates: " + c1.getCoordinate());

       c1.moveDown();
       System.out.println("After move Down: " + c1.getCoordinate());
       c1.moveRight();
       System.out.println("After move Right: " + c1.getCoordinate());
       System.out.println();

       Rectangle r1 = new Rectangle(10, 10, 5, 8);
       System.out.println("--- Testing Rectangle ---");
       r1.displayshapName();
       System.out.println("Area: " + r1.getArea());
       r1.moveUp();
       System.out.println("After move Up: " + r1.getCoordinate());
       System.out.println();

       Triangle t1 = new Triangle(20, 20, 10, 5);
       System.out.println("--- Testing Triangle ---");
       t1.displayshapName();
       System.out.println("Area: " + t1.getArea());
       t1.moveLeft();
       System.out.println("After move Left: " + t1.getCoordinate());
       System.out.println();

       System.out.println("-------- Test Polymorphism (Movable Interface) -------");
       Movable polyShape = new Circle(5, 10, 200);  
       polyShape.moveUp();
       System.out.println("Movable Circle after move up: " + polyShape.getCoordinate());

       Movable polyTriangle = new Triangle(0, 0, 15, 7);
       polyTriangle.moveRight();
       System.out.println("Movable Triangle after move right: " + polyTriangle.getCoordinate());
   }
}