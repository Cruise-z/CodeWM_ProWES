/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle within the game window.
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
    
    /** Minimum x position (left boundary of the window). */
    private static final int MIN_X = 0;
    
    /** Maximum x position (right boundary of the window). */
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
     * Moves the paddle horizontally.
     * The paddle can only move within the window boundaries.
     */
    public void move() {
        // In a full implementation, this would handle input events
        // For now, we'll simulate movement by moving left and right
        // This is a placeholder implementation
        
        // Example movement logic (would be replaced with actual input handling):
        // if (input.isLeftPressed()) {
        //     x = Math.max(MIN_X, x - SPEED);
        // } else if (input.isRightPressed()) {
        //     x = Math.min(MAX_X, x + SPEED);
        // }
    }

    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public int getX() {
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