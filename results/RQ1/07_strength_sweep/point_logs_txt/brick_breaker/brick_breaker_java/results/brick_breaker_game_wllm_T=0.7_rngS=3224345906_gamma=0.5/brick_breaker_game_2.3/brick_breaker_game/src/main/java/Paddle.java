/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's position and movement within the game area.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /** Minimum X position allowed for the paddle. */
    private static final int MIN_X = 0;
    
    /** Maximum X position allowed for the paddle. */
    private static final int MAX_X = 800 - WIDTH;
    
    /**
     * Constructs a new Paddle at the specified position.
     *
     * @param x The initial X coordinate of the paddle.
     * @param y The initial Y coordinate of the paddle.
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left or right based on the provided direction.
     * The paddle will not move outside the game boundaries.
     *
     * @param direction Direction to move (-1 for left, 1 for right, 0 for no movement).
     */
    public void move(int direction) {
        if (direction == -1) {
            // Move left
            x -= PADDLE_SPEED;
        } else if (direction == 1) {
            // Move right
            x += PADDLE_SPEED;
        }
        
        // Keep paddle within bounds
        if (x < MIN_X) {
            x = MIN_X;
        } else if (x > MAX_X) {
            x = MAX_X;
        }
    }
    
    /**
     * Default move method that does not change the paddle's position.
     * This can be used when no input is received.
     */
    public void move() {
        move(0);
    }
    
    /**
     * Gets the current X coordinate of the paddle.
     *
     * @return The X coordinate of the paddle.
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current Y coordinate of the paddle.
     *
     * @return The Y coordinate of the paddle.
     */
    public double getY() {
        return y;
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
}