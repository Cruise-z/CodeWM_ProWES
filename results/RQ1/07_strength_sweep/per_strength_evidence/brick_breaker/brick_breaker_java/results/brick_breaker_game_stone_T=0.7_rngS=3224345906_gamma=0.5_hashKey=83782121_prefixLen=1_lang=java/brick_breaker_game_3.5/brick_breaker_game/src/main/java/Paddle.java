/**
 * Paddle class represents the paddle controlled by the player in the Brick Breaker game.
 * It handles the movement of the paddle based on player input.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 10;
    
    /** Speed of the paddle movement. */
    private static final int SPEED = 5;
    
    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x x-coordinate of the paddle's starting position
     * @param y y-coordinate of the paddle's starting position
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on player input.
     * This method would typically be called every frame to update the paddle's position.
     */
    public void move() {
        // In a full implementation, this would check for input keys
        // For now, we'll leave it empty as the movement is handled externally
    }
    
    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Sets the x-coordinate of the paddle.
     *
     * @param x the new x-coordinate
     */
    public void setX(double x) {
        this.x = x;
    }
}