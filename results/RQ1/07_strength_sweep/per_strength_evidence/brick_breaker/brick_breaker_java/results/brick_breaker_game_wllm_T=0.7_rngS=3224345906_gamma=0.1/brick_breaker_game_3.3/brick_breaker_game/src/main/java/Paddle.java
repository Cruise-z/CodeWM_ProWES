/**
 * Paddle class represents the paddle that the player controls.
 * It handles the movement of the paddle within the game boundaries.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int PADDLE_SPEED = 5;
    
    /**
     * Constructs a new Paddle at the specified position.
     *
     * @param x the initial x coordinate of the paddle
     * @param y the initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left by the paddle speed.
     * Ensures the paddle doesn't move outside the left boundary of the game area.
     */
    public void moveLeft() {
        this.x = Math.max(0, this.x - PADDLE_SPEED);
    }
    
    /**
     * Moves the paddle right by the paddle speed.
     * Ensures the paddle doesn't move outside the right boundary of the game area.
     */
    public void moveRight() {
        this.x = Math.min(800 - PADDLE_WIDTH, this.x + PADDLE_SPEED);
    }
    
    /**
     * Gets the current x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the paddle.
     *
     * @return the y coordinate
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
    
    /**
     * Checks if the given coordinates are within the paddle's boundaries.
     *
     * @param testX the x coordinate to test
     * @param testY the y coordinate to test
     * @return true if the point is inside the paddle, false otherwise
     */
    public boolean contains(double testX, double testY) {
        return testX >= this.x && testX <= this.x + PADDLE_WIDTH &&
               testY >= this.y && testY <= this.y + PADDLE_HEIGHT;
    }
}