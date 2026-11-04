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
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;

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
     * Moves the paddle horizontally.
     * This method updates the paddle's x-coordinate.
     */
    public void move() {
        // In a real implementation, this would respond to input
        // For this simplified version, we'll just move it slightly
        this.x += SPEED;
        
        // Keep paddle within window bounds (simplified)
        if (this.x < 0) {
            this.x = 0;
        }
        if (this.x > 800 - WIDTH) {
            this.x = 800 - WIDTH;
        }
    }

    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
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