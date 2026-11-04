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
    private boolean passedBird;

    /**
     * Constructor for Pipe class.
     * Initializes the pipe with default values and random top pipe height.
     */
    public Pipe() {
        this.xPosition = 800; // Start off-screen to the right
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.passedBird = false;
        generate();
    }

    /**
     * Generates a new pipe with random top pipe height.
     * The bottom pipe height is calculated based on the gap and screen height.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 300)
        int maxTopHeight = 300;
        int minTopHeight = 50;
        int randomTopHeight = minTopHeight + (int)(Math.random() * (maxTopHeight - minTopHeight));
        
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeHeight = height - topPipeHeight - gap;
        this.passedBird = false;
    }

    /**
     * Moves the pipe to the left.
     * Updates the x position based on the pipe's speed.
     */
    public void move() {
        xPosition -= speed;
    }

    /**
     * Checks if the pipe has moved off the screen.
     *
     * @return true if the pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }

    /**
     * Checks if the bird has passed the pipe.
     *
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean isPassedBird() {
        return passedBird;
    }

    /**
     * Sets the flag indicating if the bird has passed the pipe.
     *
     * @param passedBird true if the bird has passed the pipe, false otherwise
     */
    public void setPassedBird(boolean passedBird) {
        this.passedBird = passedBird;
    }

    /**
     * Gets the x position of the pipe.
     *
     * @return The x position
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return The top pipe height
     */
    public double getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the height of the bottom pipe.
     *
     * @return The bottom pipe height
     */
    public double getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return The pipe width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the gap between the top and bottom pipes.
     *
     * @return The gap
     */
    public int getGap() {
        return gap;
    }
}