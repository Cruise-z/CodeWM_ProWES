/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
 */
public class Paddle {
    
    /** Width of the paddle. */
    private final int width;
    
    /** Height of the paddle. */
    private final int height;
    
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private final double y;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructs a new Paddle with specified dimensions and position.
     *
     * @param width  the width of the paddle
     * @param height the height of the paddle
     * @param x      the initial x coordinate of the paddle
     * @param y      the y coordinate of the paddle (constant)
     */
    public Paddle(int width, int height, double x, double y) {
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left or right based on the provided direction.
     * The paddle cannot move outside the game window boundaries.
     *
     * @param direction the direction to move (-1 for left, 1 for right, 0 for no movement)
     */
    public void move(int direction) {
        // Calculate new x position
        double newX = x + direction * PADDLE_SPEED;
        
        // Ensure paddle stays within window boundaries
        if (newX < 0) {
            newX = 0;
        } else if (newX + width > 800) {  // Assuming window width is 800
            newX = 800 - width;
        }
        
        x = newX;
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        move(-1);
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        move(1);
    }
    
    /**
     * Gets the current x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the paddle.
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