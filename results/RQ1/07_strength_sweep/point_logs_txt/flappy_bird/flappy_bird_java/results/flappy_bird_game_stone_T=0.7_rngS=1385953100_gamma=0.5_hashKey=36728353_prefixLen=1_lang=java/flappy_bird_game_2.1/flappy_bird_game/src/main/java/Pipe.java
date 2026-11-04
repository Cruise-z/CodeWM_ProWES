/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The height of the top part of the pipe. */
    private double topHeight;
    
    /** The height of the bottom part of the pipe. */
    private double bottomHeight;
    
    /** The width of the pipe. */
    private static final int WIDTH = 50;
    
    /** The speed at which the pipe moves horizontally. */
    private static final double SPEED = 3.0;
    
    /** The gap between the top and bottom parts of the pipe. */
    private static final int GAP = 150;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_HEIGHT = 350;
    
    /**
     * Constructs a new Pipe object at the specified x-position.
     * The pipe heights are randomly generated within valid ranges.
     * 
     * @param xPosition The initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        generate();
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     * This simulates the pipe moving toward the bird.
     */
    public void move() {
        xPosition -= SPEED;
    }
    
    /**
     * Generates new random heights for the top and bottom parts of the pipe.
     * Ensures the gap remains constant and heights are within valid bounds.
     */
    public void generate() {
        // Generate a random height for the top pipe within the allowed range
        this.topHeight = Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT) + MIN_TOP_HEIGHT;
        // Calculate the bottom pipe height based on the gap and top height
        this.bottomHeight = 400 - topHeight - GAP;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     * 
     * @return true if the pipe is no longer visible on screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition < -WIDTH;
    }
    
    /**
     * Gets the current x-coordinate of the pipe.
     * 
     * @return The x-coordinate of the pipe
     */
    public double getXPosition() {
        return xPosition;
    }
    
    /**
     * Sets the x-coordinate of the pipe.
     * 
     * @param xPosition The new x-coordinate
     */
    public void setXPosition(double xPosition) {
        this.xPosition = xPosition;
    }
    
    /**
     * Gets the height of the top part of the pipe.
     * 
     * @return The height of the top part of the pipe
     */
    public double getTopHeight() {
        return topHeight;
    }
    
    /**
     * Gets the height of the bottom part of the pipe.
     * 
     * @return The height of the bottom part of the pipe
     */
    public double getBottomHeight() {
        return bottomHeight;
    }
    
    /**
     * Gets the width of the pipe.
     * 
     * @return The width of the pipe
     */
    public int getWidth() {
        return WIDTH;
    }
}