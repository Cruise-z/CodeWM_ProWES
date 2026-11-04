/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double x;
    
    /** The height of the top pipe */
    private double topHeight;
    
    /** The height of the bottom pipe */
    private double bottomHeight;
    
    /** The gap between the top and bottom pipes */
    private static final int GAP = 150;
    
    /** The width of the pipes */
    private static final int WIDTH = 50;
    
    /** The speed at which pipes move horizontally */
    private static final double SPEED = 3.0;
    
    /** The minimum height for pipes */
    private static final int MIN_HEIGHT = 50;
    
    /** The maximum height for pipes */
    private static final int MAX_HEIGHT = 400;
    
    /** Indicates if the pipe has passed the bird */
    private boolean passed = false;

    /**
     * Constructor for Pipe class.
     * Initializes a pipe at the specified x position with random heights.
     * 
     * @param x the x-coordinate where the pipe should be positioned
     */
    public Pipe(double x) {
        this.x = x;
        generate();
    }
    
    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures the gap remains consistent and heights are within valid ranges.
     */
    public void generate() {
        // Generate a random height for the top pipe
        double randomTopHeight = Math.random() * (MAX_HEIGHT - MIN_HEIGHT) + MIN_HEIGHT;
        
        // Calculate the bottom pipe height based on the gap and top pipe height
        this.topHeight = randomTopHeight;
        this.bottomHeight = 600 - GAP - topHeight;
        
        // Reset the passed flag when generating a new pipe
        this.passed = false;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        x -= SPEED;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     * 
     * @return true if the pipe is no longer visible on screen, false otherwise
     */
    public boolean isOffScreen() {
        return x + WIDTH < 0;
    }
    
    /**
     * Gets the x-coordinate of the pipe.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return the top pipe height
     */
    public double getTopHeight() {
        return topHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return the bottom pipe height
     */
    public double getBottomHeight() {
        return bottomHeight;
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
     * Gets the gap between the top and bottom pipes.
     *
     * @return the gap
     */
    public int getGap() {
        return GAP;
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