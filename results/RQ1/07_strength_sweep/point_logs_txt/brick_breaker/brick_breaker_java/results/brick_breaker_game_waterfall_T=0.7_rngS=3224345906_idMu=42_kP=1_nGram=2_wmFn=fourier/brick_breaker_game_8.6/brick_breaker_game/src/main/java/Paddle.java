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
     * Constructs a new Paddle at the specified position.
     *
     * @param x the x coordinate of the paddle's center
     * @param y the y coordinate of the paddle's center
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle. In a real implementation, this would respond to user input.
     * For this basic implementation, it moves the paddle horizontally.
     */
    public void move() {
        // In a real implementation, this would check input state
        // For now, we'll just move it back and forth
        // This is a placeholder for actual movement logic
    }

    /**
     * Gets the x coordinate of the paddle's center.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the paddle's center.
     *
     * @return the y coordinate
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