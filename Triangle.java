public class Triangle extends Shape implements Movable {
    private int x, y;

    public Triangle(int x, int y, double base, double height) {
        this.x = x;
        this.y = y;
        this.base = base;
        this.height = height;
    }

    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    @Override
    public void displayshapName() {
        System.out.println("I am a Triangle with base " + base + " and height " + height);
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