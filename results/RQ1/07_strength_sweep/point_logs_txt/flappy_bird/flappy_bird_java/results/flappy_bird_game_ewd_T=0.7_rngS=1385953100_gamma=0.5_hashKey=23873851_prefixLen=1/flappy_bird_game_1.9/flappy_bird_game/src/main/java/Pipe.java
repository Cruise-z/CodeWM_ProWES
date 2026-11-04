/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default width of the pipe */
    private static final int DEFAULT_WIDTH = 60;
    
    /** Default height of the pipe */
    private static final int DEFAULT_HEIGHT = 300;
    
    /** X position of the pipe */
    private double xPosition;
    
    /** Height of the top pipe */
    private double topPipeHeight;
    
    /** Height of the bottom pipe */
    private double bottomPipeHeight;
    
    /** Gap between top and bottom pipes */
    private final int gap;
    
    /** Speed of the pipe movement */
    private final int speed;
    
    /** Width of the pipe */
    private final int width;
    
    /** Height of the pipe */
    private final int height;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;

    /**
     * Constructor for Pipe class.
     * Initializes the pipe with default values and random top pipe height.
     */
    public Pipe() {
        this.xPosition = 400;  // Start off-screen to the right
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.passed = false;
        generate();
    }

    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the gap and screen height.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 300)
        int maxTopHeight = 300;
        int minTopHeight = 50;
        int randomTopHeight = (int) (Math.random() * (maxTopHeight - minTopHeight + 1)) + minTopHeight;
        
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = height - randomTopHeight - gap;
        this.xPosition = 400;  // Reset x position to starting point
        this.passed = false;   // Reset passed flag
    }

    /**
     * Moves the pipe to the left by the speed amount.
     * Updates the pipe's position for animation.
     */
    public void move() {
        xPosition -= speed;
    }

    /**
     * Gets the current x position of the pipe.
     *
     * @return x position of the pipe
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return height of the top pipe
     */
    public double getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the height of the bottom pipe.
     *
     * @return height of the bottom pipe
     */
    public double getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return width of the pipe
     */
    public int getWidth() {
        return width;
    }

    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }

    /**
     * Checks if the bird has passed the pipe.
     *
     * @return true if bird has passed the pipe, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }

    /**
     * Sets the passed flag to indicate that the bird has passed the pipe.
     */
    public void setPassed() {
        this.passed = true;
    }
}