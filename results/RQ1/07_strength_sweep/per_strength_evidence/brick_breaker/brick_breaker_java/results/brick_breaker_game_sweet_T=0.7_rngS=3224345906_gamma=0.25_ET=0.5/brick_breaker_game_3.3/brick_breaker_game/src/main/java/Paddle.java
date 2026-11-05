/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * The paddle is controlled by the player and can move left and right.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private double x;
    
    /** The y-coordinate of the paddle's position. */
    private double y;
    
    /** The width of the paddle. */
    private double width;
    
    /** The height of the paddle. */
    private double height;
    
    /** The speed at which the paddle moves. */
    private double speed;

    /**
     * Constructs a new Paddle with default properties.
     * Initializes the paddle at the bottom center of the screen
     * with standard dimensions and speed.
     */
    public Paddle() {
        // Default paddle properties
        this.x = 350.0;  // Centered horizontally
        this.y = 550.0;  // Near the bottom
        this.width = 100.0;
        this.height = 20.0;
        this.speed = 5.0;
    }

    /**
     * Moves the paddle based on its current speed.
     * This method would typically be called in the game loop
     * to update the paddle's position.
     */
    public void move() {
        // In a real implementation, this would handle input
        // For now, we'll just simulate movement
        // This could be enhanced to respond to keyboard input
    }

    // Getters and setters for paddle properties (if needed)
    
    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Sets the x-coordinate of the paddle.
     *
     * @param x the new x-coordinate
     */
    public void setX(double x) {
        this.x = x;
    }

    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Sets the y-coordinate of the paddle.
     *
     * @param y the new y-coordinate
     */
    public void setY(double y) {
        this.y = y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public double getWidth() {
        return width;
    }

    /**
     * Sets the width of the paddle.
     *
     * @param width the new width
     */
    public void setWidth(double width) {
        this.width = width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public double getHeight() {
        return height;
    }

    /**
     * Sets the height of the paddle.
     *
     * @param height the new height
     */
    public void setHeight(double height) {
        this.height = height;
    }

    /**
     * Gets the speed of the paddle.
     *
     * @return the speed
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Sets the speed of the paddle.
     *
     * @param speed the new speed
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }
}