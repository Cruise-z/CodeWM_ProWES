/**
 * Paddle class represents the paddle that the player controls.
 * The paddle moves horizontally at the bottom of the screen.
 */
public class Paddle {
    
    /** Width of the paddle. */
    private final int width;
    
    /** Height of the paddle. */
    private final int height;
    
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private final int y;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructs a new Paddle with specified dimensions and position.
     *
     * @param width  the width of the paddle
     * @param height the height of the paddle
     * @param x      the initial x coordinate of the paddle
     * @param y      the y coordinate of the paddle (constant)
     */
    public Paddle(int width, int height, double x, int y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left.
     */
    public void moveLeft() {
        this.x -= PADDLE_SPEED;
    }
    
    /**
     * Moves the paddle right.
     */
    public void moveRight() {
        this.x += PADDLE_SPEED;
    }
    
    /**
     * Updates the paddle's position.
     * In a real implementation, this might handle input or AI behavior.
     */
    public void move() {
        // For now, we don't perform any automatic movement
        // Input handling would go here in a full implementation
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Sets the x coordinate of the paddle.
     *
     * @param x the new x coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
}