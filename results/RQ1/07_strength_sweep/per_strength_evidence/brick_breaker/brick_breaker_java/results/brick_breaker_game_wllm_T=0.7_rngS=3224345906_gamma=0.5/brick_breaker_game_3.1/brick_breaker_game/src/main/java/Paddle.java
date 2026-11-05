/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /**
     * Constructor for the Paddle class.
     * 
     * @param x Initial x coordinate of the paddle.
     * @param y Initial y coordinate of the paddle.
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     * The paddle will not move outside the game boundaries.
     */
    public void moveLeft() {
        this.x = Math.max(0, this.x - PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     * The paddle will not move outside the game boundaries.
     */
    public void moveRight() {
        this.x = Math.min(Game.GAME_WIDTH - PADDLE_WIDTH, this.x + PADDLE_SPEED);
    }
    
    /**
     * Gets the current x coordinate of the paddle.
     * 
     * @return The x coordinate of the paddle.
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the paddle.
     * 
     * @return The y coordinate of the paddle.
     */
    public double getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     * 
     * @return The width of the paddle.
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     * 
     * @return The height of the paddle.
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
    
    /**
     * Moves the paddle based on its current direction.
     * This method is called during each game update cycle.
     */
    public void move() {
        // For now, we don't have input handling, so we just keep the paddle in place
        // In a full implementation, this would handle keyboard input
    }
}