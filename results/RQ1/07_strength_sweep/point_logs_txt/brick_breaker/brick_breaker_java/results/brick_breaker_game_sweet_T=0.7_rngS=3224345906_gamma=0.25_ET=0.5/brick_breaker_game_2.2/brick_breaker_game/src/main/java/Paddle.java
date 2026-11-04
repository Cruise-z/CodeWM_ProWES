/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private double x;
    
    /** Y coordinate of the paddle */
    private double y;
    
    /** Width of the paddle */
    private double width;
    
    /** Height of the paddle */
    private double height;
    
    /** Speed of the paddle movement */
    private static final double SPEED = 5.0;

    /**
     * Constructor for Paddle class.
     * @param x X coordinate of the paddle
     * @param y Y coordinate of the paddle
     * @param width Width of the paddle
     * @param height Height of the paddle
     */
    public Paddle(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Move the paddle left.
     * This method updates the paddle's x-coordinate when moving left.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }

    /**
     * Move the paddle right.
     * This method updates the paddle's x-coordinate when moving right.
     */
    public void moveRight() {
        this.x += SPEED;
    }

    /**
     * Move the paddle.
     * This method updates the paddle's position based on its current velocity.
     * In a real implementation, this would be called in the game loop.
     */
    public void move() {
        // Movement logic can be extended here if needed
        // For now, movement is handled by moveLeft() and moveRight()
    }

    /**
     * Get the X coordinate of the paddle.
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Get the Y coordinate of the paddle.
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Get the width of the paddle.
     * @return the width
     */
    public double getWidth() {
        return width;
    }

    /**
     * Get the height of the paddle.
     * @return the height
     */
    public double getHeight() {
        return height;
    }
}