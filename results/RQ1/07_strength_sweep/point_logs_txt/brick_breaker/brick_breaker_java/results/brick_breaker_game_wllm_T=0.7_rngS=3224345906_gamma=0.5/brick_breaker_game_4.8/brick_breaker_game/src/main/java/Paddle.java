/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's center. */
    private double x;
    
    /** Y coordinate of the paddle's center. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 15;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 8.0;
    
    /** Minimum X position allowed for the paddle. */
    private static final int MIN_X = WIDTH / 2;
    
    /** Maximum X position allowed for the paddle. */
    private static final int MAX_X = 800 - WIDTH / 2;
    
    /**
     * Constructor to initialize the paddle at the specified position.
     *
     * @param x The initial x coordinate of the paddle center.
     * @param y The initial y coordinate of the paddle center.
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on its current velocity.
     * This method would typically be called in the game loop.
     */
    public void move() {
        // In a full implementation, this would handle input from the user
        // For now, we'll simulate continuous movement to the right
        // This is just a placeholder for the actual movement logic
        
        // Example movement logic (this would be replaced with actual input handling):
        // x += dx;
        //
        // // Keep paddle within bounds
        // if (x < MIN_X) {
        //     x = MIN_X;
        // } else if (x > MAX_X) {
        //     x = MAX_X;
        // }
    }
    
    /**
     * Gets the current x coordinate of the paddle.
     *
     * @return The x coordinate of the paddle.
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the paddle.
     *
     * @return The y coordinate of the paddle.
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