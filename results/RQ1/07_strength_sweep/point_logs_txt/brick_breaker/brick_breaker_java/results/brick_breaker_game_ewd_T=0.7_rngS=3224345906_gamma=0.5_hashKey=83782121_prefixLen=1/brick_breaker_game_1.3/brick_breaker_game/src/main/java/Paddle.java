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
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /** Minimum X position (left boundary). */
    private static final int MIN_X = 0;
    
    /** Maximum X position (right boundary). */
    private static final int MAX_X = 800 - PADDLE_WIDTH;

    /**
     * Constructs a new Paddle at the specified position.
     *
     * @param x the x coordinate of the paddle's top-left corner
     * @param y the y coordinate of the paddle's top-left corner
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle based on its current position and speed.
     * This method ensures the paddle stays within the game boundaries.
     */
    public void move() {
        // In a full implementation, this would respond to user input
        // For now, we'll simulate movement by moving left and right
        // This is a placeholder implementation
        
        // Example movement logic (would be replaced with actual input handling):
        // if (leftKeyPressed) {
        //     x -= PADDLE_SPEED;
        // } else if (rightKeyPressed) {
        //     x += PADDLE_SPEED;
        // }
        
        // Keep paddle within bounds
        if (x < MIN_X) {
            x = MIN_X;
        } else if (x > MAX_X) {
            x = MAX_X;
        }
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
        return PADDLE_WIDTH;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}