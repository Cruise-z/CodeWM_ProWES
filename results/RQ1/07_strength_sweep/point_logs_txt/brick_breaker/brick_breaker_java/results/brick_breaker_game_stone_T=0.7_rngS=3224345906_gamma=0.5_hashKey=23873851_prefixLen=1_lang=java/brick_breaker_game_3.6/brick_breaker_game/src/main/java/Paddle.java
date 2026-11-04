/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private int x;
    
    /** Y coordinate of the paddle's position. */
    private int y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;
    
    /** Minimum x position (left boundary). */
    private static final int MIN_X = 0;
    
    /** Maximum x position (right boundary). */
    private static final int MAX_X = 800 - WIDTH;
    
    /**
     * Constructor for the Paddle class.
     *
     * @param x initial x position of the paddle
     * @param y initial y position of the paddle
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on its current position and speed.
     * In a full implementation, this would respond to user input.
     */
    public void move() {
        // In a full implementation, this would check for input keys
        // For now, we'll simulate continuous movement to the right
        // This is a placeholder for actual input handling
        x += SPEED;
        
        // Keep paddle within window boundaries
        if (x < MIN_X) {
            x = MIN_X;
        } else if (x > MAX_X) {
            x = MAX_X;
        }
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return x coordinate of the paddle
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return y coordinate of the paddle
     */
    public int getY() {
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