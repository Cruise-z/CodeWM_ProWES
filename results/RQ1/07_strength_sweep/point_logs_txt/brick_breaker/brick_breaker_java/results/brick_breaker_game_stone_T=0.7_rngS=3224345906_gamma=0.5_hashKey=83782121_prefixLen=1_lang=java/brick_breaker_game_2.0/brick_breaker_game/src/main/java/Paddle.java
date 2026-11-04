/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;
    
    /**
     * Constructs a new Paddle at the specified position.
     *
     * @param x the x coordinate of the paddle's top-left corner
     * @param y the y coordinate of the paddle's top-left corner
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle to the left.
     * The paddle will not move beyond the left edge of the game area.
     */
    public void moveLeft() {
        this.x = Math.max(0, this.x - SPEED);
    }
    
    /**
     * Moves the paddle to the right.
     * The paddle will not move beyond the right edge of the game area.
     */
    public void moveRight() {
        // Assuming game width is 800, but we'll use a more flexible approach
        // by calculating it from the game class or passing it as parameter
        this.x = Math.min(800 - WIDTH, this.x + SPEED);
    }
    
    /**
     * Updates the paddle's position.
     * In a real game, this would be called every frame.
     */
    public void move() {
        // Placeholder for potential future logic
        // Currently, movement is handled by moveLeft() and moveRight()
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public double getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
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