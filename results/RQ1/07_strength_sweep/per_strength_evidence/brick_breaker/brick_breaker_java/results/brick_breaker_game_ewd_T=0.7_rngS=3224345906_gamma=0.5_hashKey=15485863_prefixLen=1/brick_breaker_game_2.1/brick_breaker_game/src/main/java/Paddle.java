/**
 * Paddle class represents the paddle that the player controls in the Brick Breaker game.
 * The paddle moves horizontally at the bottom of the screen to bounce the ball.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private double xPosition;
    
    /** The y-coordinate of the paddle's position. */
    private double yPosition;
    
    /** The width of the paddle. */
    private double width;
    
    /** The height of the paddle. */
    private double height;
    
    /** The speed at which the paddle moves. */
    private double speed;

    /**
     * Default constructor for the Paddle class.
     * Initializes the paddle with default values.
     */
    public Paddle() {
        this.xPosition = 0.0;
        this.yPosition = 0.0;
        this.width = 100.0;
        this.height = 10.0;
        this.speed = 5.0;
    }

    /**
     * Moves the paddle horizontally.
     * In a real implementation, this would be called with input from the player
     * to move the paddle left or right.
     */
    public void move() {
        // In a real implementation, this would handle input to move the paddle
        // For now, we'll leave it as a placeholder
    }

    // Getters and setters for the paddle properties
    
    /**
     * Gets the x-coordinate of the paddle's position.
     *
     * @return the x-coordinate of the paddle's position
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Sets the x-coordinate of the paddle's position.
     *
     * @param xPosition the new x-coordinate of the paddle's position
     */
    public void setXPosition(double xPosition) {
        this.xPosition = xPosition;
    }

    /**
     * Gets the y-coordinate of the paddle's position.
     *
     * @return the y-coordinate of the paddle's position
     */
    public double getYPosition() {
        return yPosition;
    }

    /**
     * Sets the y-coordinate of the paddle's position.
     *
     * @param yPosition the new y-coordinate of the paddle's position
     */
    public void setYPosition(double yPosition) {
        this.yPosition = yPosition;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width of the paddle
     */
    public double getWidth() {
        return width;
    }

    /**
     * Sets the width of the paddle.
     *
     * @param width the new width of the paddle
     */
    public void setWidth(double width) {
        this.width = width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height of the paddle
     */
    public double getHeight() {
        return height;
    }

    /**
     * Sets the height of the paddle.
     *
     * @param height the new height of the paddle
     */
    public void setHeight(double height) {
        this.height = height;
    }

    /**
     * Gets the speed of the paddle.
     *
     * @return the speed of the paddle
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Sets the speed of the paddle.
     *
     * @param speed the new speed of the paddle
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }
}