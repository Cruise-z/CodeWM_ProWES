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
     * Constructor initializes the paddle at the specified position.
     *
     * @param x the initial x-coordinate of the paddle
     * @param y the initial y-coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle left or right based on user input.
     * This method would typically be called from the game loop
     * and updated with input from the user.
     */
    public void move() {
        // In a full implementation, this would respond to user input
        // For now, we'll simulate movement
        // Example: if (leftPressed) x -= PADDLE_SPEED;
        // Example: if (rightPressed) x += PADDLE_SPEED;
        
        // Keep paddle within screen boundaries
        if (x < 0) {
            x = 0;
        } else if (x > 800 - PADDLE_WIDTH) {
            x = 800 - PADDLE_WIDTH;
        }
    }

    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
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