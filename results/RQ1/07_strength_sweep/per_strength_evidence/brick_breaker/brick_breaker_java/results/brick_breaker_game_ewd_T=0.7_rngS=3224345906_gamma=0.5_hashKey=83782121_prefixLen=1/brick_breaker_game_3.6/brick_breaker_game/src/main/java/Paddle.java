/**
 * Paddle class represents the paddle controlled by the player in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** The x-coordinate of the paddle's top-left corner. */
    private int x;
    
    /** The y-coordinate of the paddle's top-left corner. */
    private int y;
    
    /** The width of the paddle. */
    private int width;
    
    /** The height of the paddle. */
    private int height;
    
    /** The speed at which the paddle moves. */
    private static final int MOVE_SPEED = 5;
    
    /**
     * Constructor for the Paddle class.
     *
     * @param x      the initial x-coordinate of the paddle
     * @param y      the initial y-coordinate of the paddle
     * @param width  the width of the paddle
     * @param height the height of the paddle
     */
    public Paddle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Moves the paddle based on user input.
     * In a full implementation, this would respond to keyboard input.
     * For now, it moves the paddle horizontally within the screen boundaries.
     */
    public void move() {
        // Example movement logic - in a real game, this would be controlled by input
        // For simplicity in this basic implementation, we'll just move it back and forth
        // This is a placeholder for actual input handling
        x += MOVE_SPEED;
        
        // Bounce off the right edge
        if (x + width > 600) {
            x = 600 - width;
        }
        
        // Bounce off the left edge
        if (x < 0) {
            x = 0;
        }
    }
    
    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}