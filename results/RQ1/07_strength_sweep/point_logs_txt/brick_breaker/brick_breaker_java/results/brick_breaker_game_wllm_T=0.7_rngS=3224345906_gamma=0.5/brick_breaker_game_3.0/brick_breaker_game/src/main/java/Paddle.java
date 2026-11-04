/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's movement and position within the game area.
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
    
    /** Minimum X position allowed for the paddle. */
    private static final int MIN_X = 0;
    
    /** Maximum X position allowed for the paddle. */
    private static final int MAX_X = 800 - PADDLE_WIDTH;
    
    /**
     * Constructor for the Paddle class.
     * 
     * @param x Initial X coordinate of the paddle.
     * @param y Initial Y coordinate of the paddle.
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     * Ensures the paddle doesn't move outside the game area.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     * Ensures the paddle doesn't move outside the game area.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + PADDLE_SPEED);
    }
    
    /**
     * Gets the current X coordinate of the paddle.
     * 
     * @return The X coordinate of the paddle.
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current Y coordinate of the paddle.
     * 
     * @return The Y coordinate of the paddle.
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
     * Checks if the paddle intersects with another object.
     * 
     * @param other The object to check intersection with.
     * @return true if the paddle intersects with the other object, false otherwise.
     */
    public boolean intersects(Object other) {
        if (other instanceof Ball) {
            Ball ball = (Ball) other;
            return ball.getX() >= this.x && 
                   ball.getX() <= this.x + PADDLE_WIDTH &&
                   ball.getY() >= this.y && 
                   ball.getY() <= this.y + PADDLE_HEIGHT;
        } else if (other instanceof Brick) {
            Brick brick = (Brick) other;
            return brick.getX() <= this.x + PADDLE_WIDTH &&
                   brick.getX() + brick.getWidth() >= this.x &&
                   brick.getY() <= this.y + PADDLE_HEIGHT &&
                   brick.getY() + brick.getHeight() >= this.y;
        }
        return false;
    }
}