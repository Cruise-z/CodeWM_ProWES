/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation logic.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The height of the top part of the pipe. */
    private double topHeight;
    
    /** The gap between the top and bottom pipes. */
    private static final int GAP = 150;
    
    /** The width of the pipe. */
    private static final int WIDTH = 50;
    
    /** The speed at which the pipe moves horizontally. */
    private static final double SPEED = 3.0;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_HEIGHT = 350;
    
    /** The y-coordinate of the bottom pipe. */
    private double bottomY;
    
    /** The height of the bottom pipe. */
    private double bottomHeight;
    
    /** Flag indicating if the pipe has passed the bird. */
    private boolean passed;
    
    /**
     * Constructs a new Pipe object at the specified x-position.
     * The pipe height is randomly generated within valid bounds.
     *
     * @param xPosition The initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.passed = false;
        generate();
    }
    
    /**
     * Generates a new random pipe height.
     * The top height is randomized between MIN_TOP_HEIGHT and MAX_TOP_HEIGHT.
     * The bottom pipe height is calculated based on the gap and screen constraints.
     */
    public void generate() {
        this.topHeight = Math.random() * (MAX_TOP_HEIGHT - MIN_TOP_HEIGHT) + MIN_TOP_HEIGHT;
        this.bottomY = topHeight + GAP;
        this.bottomHeight = 400 - bottomY;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= SPEED;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is no longer visible on screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + WIDTH < 0;
    }
    
    /**
     * Gets the x-coordinate of the pipe.
     *
     * @return The x-coordinate of the pipe
     */
    public double getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the height of the top part of the pipe.
     *
     * @return The height of the top pipe
     */
    public double getTopHeight() {
        return topHeight;
    }
    
    /**
     * Gets the y-coordinate of the bottom part of the pipe.
     *
     * @return The y-coordinate of the bottom pipe
     */
    public double getBottomY() {
        return bottomY;
    }
    
    /**
     * Gets the height of the bottom part of the pipe.
     *
     * @return The height of the bottom pipe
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
    
    /**
     * Checks if the bird has passed this pipe.
     *
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Marks the pipe as passed by the bird.
     */
    public void setPassed() {
        this.passed = true;
    }
}