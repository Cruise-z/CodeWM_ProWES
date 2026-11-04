/**
 * Brick class represents a brick in the Brick Breaker game.
 * It handles the properties and behavior of individual bricks.
 */
public class Brick {
    /** X coordinate of the brick's top-left corner. */
    private int x;
    
    /** Y coordinate of the brick's top-left corner. */
    private int y;
    
    /** Width of the brick. */
    private int width;
    
    /** Height of the brick. */
    private int height;
    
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
     * @param width  width of the brick
     * @param height height of the brick
     * @param color  color of the brick
     */
    public Brick(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
        this.destroyed = false;
    }
    
    /**
     * Destroys the brick.
     * This method marks the brick as destroyed.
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
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the brick.
     *
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the brick.
     *
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the brick.
     *
     * @return height
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the color of the brick.
     *
     * @return color
     */
    public Color getColor() {
        return color;
    }
}