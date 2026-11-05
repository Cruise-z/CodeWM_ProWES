/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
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
    
    /** Speed at which the paddle moves. */
    private static final int MOVE_SPEED = 5;
    
    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x initial x coordinate of the paddle
     * @param y initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left or right based on the input.
     * The paddle cannot move outside the game boundaries.
     *
     * @param direction -1 for left, 1 for right, 0 for no movement
     */
    public void move(int direction) {
        // Calculate new x position
        double newX = x + direction * MOVE_SPEED;
        
        // Ensure paddle stays within game boundaries
        if (newX < 0) {
            newX = 0;
        } else if (newX + WIDTH > 800) { // Assuming game width is 800
            newX = 800 - WIDTH;
        }
        
        x = newX;
    }
    
    /**
     * Default move method that moves the paddle to the center.
     * This method is called when no input is received.
     */
    public void move() {
        // Default behavior - no movement
        // In a full implementation, this might handle continuous movement
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }
}