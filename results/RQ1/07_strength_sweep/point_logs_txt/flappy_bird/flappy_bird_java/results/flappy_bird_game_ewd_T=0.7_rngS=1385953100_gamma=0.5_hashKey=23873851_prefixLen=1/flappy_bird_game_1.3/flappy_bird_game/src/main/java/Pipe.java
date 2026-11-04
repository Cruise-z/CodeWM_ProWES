/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default width of the pipe */
    private static final int DEFAULT_WIDTH = 50;
    
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default height of the pipe */
    private static final int DEFAULT_PIPE_HEIGHT = 300;
    
    /** Width of the pipe */
    private int width;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Speed at which pipes move */
    private int speed;
    
    /** Height of the pipe */
    private int pipeHeight;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Y position of the top pipe */
    private int topPipeY;
    
    /** Y position of the bottom pipe */
    private int bottomPipeY;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor for Pipe class.
     * Initializes the pipe with default values.
     */
    public Pipe() {
        this.width = DEFAULT_WIDTH;
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.pipeHeight = DEFAULT_PIPE_HEIGHT;
        this.xPosition = 800; // Start off-screen to the right
        this.passed = false;
        generate();
    }
    
    /**
     * Constructor for Pipe class with custom parameters.
     *
     * @param width Width of the pipe
     * @param gap Gap between top and bottom pipes
     * @param speed Speed at which pipes move
     * @param pipeHeight Height of the pipe
     */
    public Pipe(int width, int gap, int speed, int pipeHeight) {
        this.width = width;
        this.gap = gap;
        this.speed = speed;
        this.pipeHeight = pipeHeight;
        this.xPosition = 800; // Start off-screen to the right
        this.passed = false;
        generate();
    }
    
    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe is positioned accordingly.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 300)
        int topPipeRandomHeight = 50 + (int)(Math.random() * 250);
        
        // Set positions based on the generated height
        this.topPipeY = 0;
        this.topPipeHeight = topPipeRandomHeight;
        this.bottomPipeY = topPipeRandomHeight + gap;
        this.bottomPipeHeight = pipeHeight - (topPipeRandomHeight + gap);
    }
    
    /**
     * Moves the pipe to the left by the speed amount.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe has moved off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }
    
    /**
     * Gets the x position of the pipe.
     *
     * @return x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the y position of the top pipe.
     *
     * @return y position of the top pipe
     */
    public int getTopPipeY() {
        return topPipeY;
    }
    
    /**
     * Gets the height of the top pipe.
     *
     * @return height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     *
     * @return y position of the bottom pipe
     */
    public int getBottomPipeY() {
        return bottomPipeY;
    }
    
    /**
     * Gets the height of the bottom pipe.
     *
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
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
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Sets the passed flag to indicate that the bird has passed this pipe.
     */
    public void setPassed() {
        this.passed = true;
    }
}