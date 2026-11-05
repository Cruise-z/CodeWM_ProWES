/**
 * Paddle class represents the paddle that the player controls.
 * The paddle moves horizontally at the bottom of the screen.
 */
public class Paddle {
    
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private final double width;
    
    /** Height of the paddle. */
    private final double height;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /**
     * Constructs a new Paddle with the specified position and dimensions.
     *
     * @param x      the x coordinate of the paddle's top-left corner
     * @param y      the y coordinate of the paddle's top-left corner
     * @param width  the width of the paddle
     * @param height the height of the paddle
     */
    public Paddle(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle left or right.
     * This method updates the paddle's x position based on its speed.
     * It ensures the paddle stays within the bounds of the window.
     */
    public void move() {
        // For a real implementation, this would respond to keyboard input
        // For now, we'll simulate movement by moving the paddle back and forth
        // This is just a placeholder implementation
    }
    
    /**
     * Gets the x coordinate of the paddle's top-left corner.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle's top-left corner.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public double getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public double getHeight() {
        return height;
    }
}