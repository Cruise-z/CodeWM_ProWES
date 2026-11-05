/**
 * Paddle class that represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position within the game.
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
     * Default constructor for the Paddle class.
     * Initializes the paddle with default values.
     */
    public Paddle() {
        this.x = 300.0;  // Default x position
        this.y = 550.0;  // Default y position
        this.width = 100.0;  // Default width
        this.height = 10.0;  // Default height
        this.speed = 5.0;  // Default speed
    }

    /**
     * Moves the paddle horizontally.
     * This method updates the paddle's x-coordinate based on its speed.
     */
    public void move() {
        // In a real implementation, this would handle input to move the paddle
        // For now, we'll just keep it simple
        this.x += this.speed;
    }

    // Getters and setters for paddle properties
    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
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