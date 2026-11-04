/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position within the game window.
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
    private static final double MOVE_SPEED = 5.0;
    
    /** Minimum X position (left boundary of the game window). */
    private static final double MIN_X = 0;
    
    /** Maximum X position (right boundary of the game window). */
    private static final double MAX_X = 800 - 100; // Assuming window width is 800 and paddle width is 100
    
    /**
     * Constructor for the Paddle class.
     * 
     * @param x initial X coordinate of the paddle
     * @param y initial Y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
        this.width = 100;
        this.height = 10;
    }
    
    /**
     * Moves the paddle left or right based on the provided direction.
     * 
     * @param direction -1 for left, 1 for right, 0 for no movement
     */
    public void move(int direction) {
        // Calculate new X position based on direction and speed
        double newX = x + direction * MOVE_SPEED;
        
        // Ensure paddle stays within game boundaries
        if (newX < MIN_X) {
            x = MIN_X;
        } else if (newX > MAX_X) {
            x = MAX_X;
        } else {
            x = newX;
        }
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        move(-1);
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        move(1);
    }
    
    /**
     * Gets the current X coordinate of the paddle.
     * 
     * @return X coordinate of the paddle
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current Y coordinate of the paddle.
     * 
     * @return Y coordinate of the paddle
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     * 
     * @return width of the paddle
     */
    public double getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     * 
     * @return height of the paddle
     */
    public double getHeight() {
        return height;
    }
}