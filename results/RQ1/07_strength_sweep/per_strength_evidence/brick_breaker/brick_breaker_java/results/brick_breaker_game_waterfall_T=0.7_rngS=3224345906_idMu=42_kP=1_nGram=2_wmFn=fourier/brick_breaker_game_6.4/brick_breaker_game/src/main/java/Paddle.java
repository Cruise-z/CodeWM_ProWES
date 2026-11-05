/**
 * Paddle class represents the paddle that the player controls in the Brick Breaker game.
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
    private static final double SPEED = 5.0;
    
    /**
     * Constructor initializes the paddle at the specified position.
     *
     * @param x X coordinate of the paddle's center
     * @param y Y coordinate of the paddle's center
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on keyboard input.
     * In a real implementation, this would respond to keyboard events.
     * For this basic implementation, it moves the paddle to a fixed position.
     */
    public void move() {
        // This is a simplified movement for demonstration purposes.
        // In a real implementation, this would respond to keyboard input.
        // For now, we'll just move it to a fixed position.
        this.x = 400; // Centered in the window for simplicity
    }
    
    /**
     * Gets the X coordinate of the paddle's center.
     *
     * @return X coordinate of the paddle's center
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle's center.
     *
     * @return Y coordinate of the paddle's center
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return Width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return Height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }
}