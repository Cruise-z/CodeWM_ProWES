/**
 * Brick class represents a brick in the Brick Breaker game.
 * Each brick has a position, dimensions, and color.
 */
public class Brick {
    /** X coordinate of the brick's top-left corner. */
    private double x;
    
    /** Y coordinate of the brick's top-left corner. */
    private double y;
    
    /** Width of the brick. */
    private double width;
    
    /** Height of the brick. */
    private double height;
    
    /** Color of the brick. */
    private Color color;
    
    /** Indicates whether the brick is destroyed. */
    private boolean destroyed;
    
    /**
     * Enum representing the color of a brick.
     */
    public enum Color {
        RED,
        ORANGE,
        YELLOW,
        GREEN,
        BLUE
    }
    
    /**
     * Constructor initializes the brick with given position, dimensions, and color.
     *
     * @param x      X coordinate of the brick's top-left corner
     * @param y      Y coordinate of the brick's top-left corner
     * @param width  Width of the brick
     * @param height Height of the brick
     * @param color  Color of the brick
     */
    public Brick(double x, double y, double width, double height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick.
     * After calling this method, the brick is considered destroyed.
     */
    public void destroy() {
        this.destroyed = true;
    }
    
    /**
     * Checks if the brick is destroyed.
     *
     * @return true if the brick is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }
    
    /**
     * Gets the X coordinate of the brick.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the brick.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return the width
     */
    public double getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return the height
     */
    public double getHeight() {
        return height;
    }
    
    /**
     * Gets the color of the brick.
     *
     * @return the color
     */
    public Color getColor() {
        return color;
    }
}