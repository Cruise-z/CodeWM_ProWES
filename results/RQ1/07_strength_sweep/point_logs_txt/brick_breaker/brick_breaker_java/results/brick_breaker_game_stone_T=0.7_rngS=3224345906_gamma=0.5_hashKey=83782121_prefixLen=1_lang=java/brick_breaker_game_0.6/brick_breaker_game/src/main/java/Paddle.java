/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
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
     * @param x the initial x coordinate of the paddle
     * @param y the initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left or right based on the input direction.
     * The paddle is constrained within the game boundaries.
     *
     * @param direction the direction to move (-1 for left, 1 for right, 0 for no movement)
     */
    public void move(int direction) {
        // Update x position based on direction and speed
        x += direction * MOVE_SPEED;
        
        // Constrain paddle within game boundaries
        // Left boundary
        if (x < 0) {
            x = 0;
        }
        
        // Right boundary
        // Assuming game width is 800 (from Game.java)
        if (x + WIDTH > 800) {
            x = 800 - WIDTH;
        }
    }
    
    /**
     * Default move method that moves the paddle to the center.
     * This is a placeholder method that can be extended for more complex movement.
     */
    public void move() {
        // Default implementation does nothing
        // In a full implementation, this might handle continuous movement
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
}