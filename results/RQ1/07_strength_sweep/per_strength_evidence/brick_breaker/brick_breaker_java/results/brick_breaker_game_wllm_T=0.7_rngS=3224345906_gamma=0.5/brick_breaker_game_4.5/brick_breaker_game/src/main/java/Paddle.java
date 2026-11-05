/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's movement and positioning within the game area.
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
    private static final int MOVE_SPEED = 8;
    
    /** Minimum X position (left boundary). */
    private static final int MIN_X = 0;
    
    /** Maximum X position (right boundary). */
    private static final int MAX_X = 800 - WIDTH; // Assuming GAME_WIDTH is 800
    
    /**
     * Constructor to initialize the paddle at the specified position.
     *
     * @param x The initial X coordinate of the paddle.
     * @param y The initial Y coordinate of the paddle.
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left.
     * Ensures the paddle doesn't move outside the game boundaries.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - MOVE_SPEED);
    }
    
    /**
     * Moves the paddle right.
     * Ensures the paddle doesn't move outside the game boundaries.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + MOVE_SPEED);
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
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return The height of the paddle.
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Checks if the ball intersects with the paddle.
     * This method is used for collision detection.
     *
     * @param ball The ball to check intersection with.
     * @return true if the ball intersects with the paddle, false otherwise.
     */
    public boolean intersects(Ball ball) {
        return ball.getX() + ball.getRadius() > this.x &&
               ball.getX() - ball.getRadius() < this.x + WIDTH &&
               ball.getY() + ball.getRadius() > this.y &&
               ball.getY() - ball.getRadius() < this.y + HEIGHT;
    }
}