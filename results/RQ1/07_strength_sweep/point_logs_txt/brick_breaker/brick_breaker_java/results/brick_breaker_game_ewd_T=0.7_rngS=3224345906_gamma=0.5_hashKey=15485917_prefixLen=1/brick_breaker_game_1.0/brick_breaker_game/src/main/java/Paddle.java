/**
 * Paddle class represents the paddle that the player controls.
 * This class handles the paddle's movement logic.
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
    private static final int SPEED = 5;

    /**
     * Constructor for the Paddle class.
     *
     * @param x initial x coordinate of the paddle
     * @param y initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle.
     * In a real implementation, this would respond to user input.
     * For this basic implementation, it moves the paddle horizontally.
     */
    public void move() {
        // In a real game, this would be controlled by user input
        // For simplicity, we'll just move it back and forth
        x += SPEED;
        
        // Simple boundary checking to keep paddle within screen
        if (x < 0) {
            x = 0;
        } else if (x > 800 - WIDTH) {
            x = 800 - WIDTH;
        }
    }

    /**
     * Gets the x coordinate of the paddle.
     *
     * @return x coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the paddle.
     *
     * @return y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return height
     */
    public int getHeight() {
        return HEIGHT;
    }
}