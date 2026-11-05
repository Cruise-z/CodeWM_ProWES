/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle's center. */
    private double x;
    
    /** Y coordinate of the paddle's center. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final double SPEED = 5.0;
    
    /** Minimum X position (left edge of the window). */
    private static final int MIN_X = WIDTH / 2;
    
    /** Maximum X position (right edge of the window). */
    private static final int MAX_X = 800 - WIDTH / 2;
    
    /**
     * Constructs a new Paddle at the specified position.
     *
     * @param x the initial X coordinate of the paddle's center
     * @param y the initial Y coordinate of the paddle's center
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + SPEED);
    }
    
    /**
     * Moves the paddle based on input (in a real implementation).
     * Currently moves right by default for demonstration.
     */
    public void move() {
        // In a real implementation, this would respond to user input
        // For now, we'll just move it to the right
        moveRight();
    }
    
    /**
     * Gets the X coordinate of the paddle's center.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle's center.
     *
     * @return the Y coordinate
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