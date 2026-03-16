public class Circle extends Shape implements Movable {
   protected double radius;
   private int x, y; 
   private final double PI = Math.PI;

   public Circle(int x, int y, double radius) {
       this.x = x;
       this.y = y;
       this.radius = radius;
   }

   @Override
   public double getArea() {
       return PI * Math.pow(this.radius, 2);
   }

   @Override
   public void displayshapName() {
       System.out.println("Drawing a Circle of radius " + this.radius);
   }

   @Override
   public String getCoordinate() {
       return "(" + x + "," + y + ")";
   }

   @Override
   public void moveUp() { y++; }
   @Override
   public void moveDown() { y--; }
   @Override
   public void moveLeft() { x--; }
   @Override
   public void moveRight() { x++; }
}