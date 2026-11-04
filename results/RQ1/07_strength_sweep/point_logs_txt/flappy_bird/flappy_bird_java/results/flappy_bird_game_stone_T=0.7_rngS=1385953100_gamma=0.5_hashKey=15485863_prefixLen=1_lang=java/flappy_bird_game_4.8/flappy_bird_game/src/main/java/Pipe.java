/**
 * Pipe represents a pair of pipes (top and bottom) in the Flappy Bird game.
 * It handles pipe generation, movement, and position.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double xPosition;
    
    /** The gap between the top and bottom pipes */
    private static final int GAP = 150;
    
    /** The width of the pipe */
    private static final int WIDTH = 50;
    
    /** The speed at which pipes move horizontally */
    private static final double SPEED = 3.0;
    
    /** The minimum height for a pipe */
    private static final int MIN_HEIGHT = 50;
    
    /** The maximum height for a pipe */
    private static final int MAX_HEIGHT = 350;
    
    /** The top pipe's height */
    private int topHeight;
    
    /** The bottom pipe's starting y-coordinate */
    private double bottomY;
    
    /** Indicates if the pipe has passed the bird */
    private boolean passed;

    /**
     * Constructs a new Pipe at the specified x-coordinate.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.passed = false;
        generate();
    }

    /**
     * Generates new pipe heights.
     * Randomly determines the top pipe height and calculates the bottom pipe position.
     */
    public void generate() {
        // Generate a random height for the top pipe within the valid range
        this.topHeight = MIN_HEIGHT + (int)(Math.random() * (MAX_HEIGHT - MIN_HEIGHT));
        // Calculate the bottom pipe's starting y-coordinate
        this.bottomY = topHeight + GAP;
        // Reset the passed flag
        this.passed = false;
    }

    /**
     * Updates the pipe's position by moving it horizontally.
     * If the pipe moves off-screen, it regenerates.
     */
    public void move() {
        xPosition -= SPEED;
        
        // If the pipe has moved off the left side of the screen, regenerate it
        if (xPosition < -WIDTH) {
            xPosition = 400; // Reset to the right edge
            generate();
        }
    }

    /**
     * Checks if the bird has passed this pipe.
     * 
     * @param birdX the x-coordinate of the bird
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean hasPassed(double birdX) {
        if (!passed && birdX > xPosition + WIDTH) {
            passed = true;
            return true;
        }
        return false;
    }

    /**
     * Gets the x-coordinate of the pipe.
     * 
     * @return the x-position
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the height of the top pipe.
     * 
     * @return the top pipe height
     */
    public int getTopHeight() {
        return topHeight;
    }

    /**
     * Gets the y-coordinate of the bottom pipe.
     * 
     * @return the bottom pipe y-coordinate
     */
    public double getBottomY() {
        return bottomY;
    }

    /**
     * Gets the width of the pipe.
     * 
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Checks if the given coordinates are inside the pipe.
     * 
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the coordinates are inside the pipe, false otherwise
     */
    public boolean isInside(double x, double y) {
        // Check if x-coordinate is within the pipe's width
        if (x >= xPosition && x <= xPosition + WIDTH) {
            // Check if y-coordinate is within the top or bottom pipe
            return (y <= topHeight || y >= bottomY);
        }
        return false;
    }
}