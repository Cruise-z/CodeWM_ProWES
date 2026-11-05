/**
 * Ball class represents the ball in the Brick Breaker game.
 * It handles the movement and bouncing of the ball.
 */
public class Ball {
    /** X coordinate of the ball's position. */
    private double x;
    
    /** Y coordinate of the ball's position. */
    private double y;
    
    /** Width of the ball. */
    private static final int WIDTH = 20;
    
    /** Height of the ball. */
    private static final int HEIGHT = 20;
    
    /** X velocity of the ball. */
    private double dx;
    
    /** Y velocity of the ball. */
    private double dy;
    
    /** Speed of the ball. */
    private static final double SPEED = 3.0;
    
    /**
     * Constructor to initialize the ball at a given position.
     *
     * @param x the initial x coordinate of the ball
     * @param y the initial y coordinate of the ball
     */
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        // Initialize velocity with random direction
        this.dx = SPEED;
        this.dy = -SPEED;
    }
    
    /**
     * Moves the ball based on its current velocity.
     */
    public void move() {
        x += dx;
        y += dy;
    }
    
    /**
     * Makes the ball bounce off surfaces.
     * Changes the vertical velocity to reverse the direction.
     */
    public void bounce() {
        dy = -dy;
    }
    
    /**
     * Makes the ball bounce off horizontal surfaces (walls).
     * Changes the horizontal velocity to reverse the direction.
     */
    public void bounceX() {
        dx = -dx;
    }
    
    /**
     * Makes the ball bounce off vertical surfaces (ceiling/floor).
     * Changes the vertical velocity to reverse the direction.
     */
    public void bounceY() {
        dy = -dy;
    }
    
    /**
     * Gets the x coordinate of the ball.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the ball.
     *
     * @return the y coordinate
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the ball.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the ball.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Checks if the ball intersects with another object.
     * This is a simplified implementation for the basic structure.
     *
     * @param other the object to check intersection with
     * @return true if they intersect, false otherwise
     */
    public boolean intersects(Object other) {
        // This is a simplified implementation for the basic structure
        // In a full implementation, this would check actual bounding box intersection
        // For now we'll return a placeholder value
        // In a real implementation, this should check if the ball intersects with
        // the other object's bounding box
        return false;
    }
}