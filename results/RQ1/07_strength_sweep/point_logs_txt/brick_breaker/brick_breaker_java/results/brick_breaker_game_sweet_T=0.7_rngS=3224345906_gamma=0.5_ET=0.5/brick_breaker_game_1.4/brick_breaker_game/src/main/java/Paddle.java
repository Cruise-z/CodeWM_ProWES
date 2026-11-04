/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private double x;
    
    /** Y coordinate of the paddle */
    private double y;
    
    /** Width of the paddle */
    private static final int WIDTH = 100;
    
    /** Height of the paddle */
    private static final int HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final double SPEED = 5.0;
    
    /**
     * Constructor to initialize the paddle at the specified position.
     *
     * @param x the initial x coordinate of the paddle
     * @param y the initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Move the paddle left.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }
    
    /**
     * Move the paddle right.
     */
    public void moveRight() {
        this.x += SPEED;
    }
    
    /**
     * Move the paddle based on its current state.
     * In a real implementation, this would be called in the game loop.
     */
    public void move() {
        // Placeholder for future implementation
        // This method could handle continuous movement or input handling
    }
    
    /**
     * Get the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Get the y coordinate of the paddle.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Get the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Get the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}