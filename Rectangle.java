public class Rectangle extends Shape implements Movable {
    private int x, y;

    public Rectangle(int x, int y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public void displayshapName() {
        System.out.println("I am a Rectangle with width " + width + " and height " + height);
    }

    @Override
    public String getCoordinate() {
        return "(" + x + "," + y + ")";
    }

    // Movable Methods
    @Override
    public void moveUp() { y++; }
    @Override
    public void moveDown() { y--; }
    @Override
    public void moveLeft() { x--; }
    @Override
    public void moveRight() { x++; }
}