/**
 * Paddle class represents the paddle that the player controls.
 * It handles the movement of the paddle within the game boundaries.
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
     * In a real implementation, this would be called based on player input.
     */
    public void move() {
        // In a real implementation, this would move the paddle based on input
        // For now, we just simulate movement
        this.xPosition += this.speed;
    }

    // Getters and setters for the paddle properties
    public double getxPosition() {
        return xPosition;
    }

    public void setxPosition(double xPosition) {
        this.xPosition = xPosition;
    }

    public double getyPosition() {
        return yPosition;
    }

    public void setyPosition(double yPosition) {
        this.yPosition = yPosition;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}