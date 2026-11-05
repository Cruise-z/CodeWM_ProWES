/**
 * Pipe class represents the pipes in the Flappy Bird game.
 * This class handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    /** Default speed at which pipes move leftward */
    private static final int DEFAULT_SPEED = 3;
    /** Default width of the pipes */
    private static final int PIPE_WIDTH = 50;
    /** Default height of the pipes */
    private static final int PIPE_HEIGHT = 300;
    /** Default x position where pipes start */
    private static final int DEFAULT_PIPE_X = 400;
    
    /** X position of the pipe */
    private int xPosition;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between top and bottom pipes */
    private final int gap;
    /** Speed of pipe movement */
    private final int speed;
    /** Width of the pipe */
    private final int pipeWidth;
    /** Height of the pipe */
    private final int pipeHeight;
    /** Flag indicating if pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor for Pipe class with default values.
     */
    public Pipe() {
        this(DEFAULT_PIPE_X, DEFAULT_GAP, DEFAULT_SPEED, PIPE_WIDTH, PIPE_HEIGHT);
    }
    
    /**
     * Constructor for Pipe class with custom parameters.
     * 
     * @param xPosition Initial x position of the pipe
     * @param gap Gap between top and bottom pipes
     * @param speed Speed of pipe movement
     * @param pipeWidth Width of the pipe
     * @param pipeHeight Height of the pipe
     */
    public Pipe(int xPosition, int gap, int speed, int pipeWidth, int pipeHeight) {
        this.xPosition = xPosition;
        this.gap = gap;
        this.speed = speed;
        this.pipeWidth = pipeWidth;
        this.pipeHeight = pipeHeight;
        this.passed = false;
        generate();
    }
    
    /**
     * Generate new random pipe heights.
     * This method creates a new set of pipe heights for the next pair of pipes.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 250)
        int topHeight = 50 + (int)(Math.random() * 200);
        
        // Calculate bottom pipe height based on top pipe height and gap
        this.topPipeHeight = topHeight;
        this.bottomPipeHeight = pipeHeight - topHeight - gap;
        
        // Reset the passed flag when generating new pipes
        this.passed = false;
    }
    
    /**
     * Move the pipe to the left.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Get the x position of the pipe.
     * 
     * @return x position of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the height of the top pipe.
     * 
     * @return height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Get the height of the bottom pipe.
     * 
     * @return height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Get the width of the pipe.
     * 
     * @return width of the pipe
     */
    public int getPipeWidth() {
        return pipeWidth;
    }
    
    /**
     * Get the gap between pipes.
     * 
     * @return gap between pipes
     */
    public int getGap() {
        return gap;
    }
    
    /**
     * Check if the pipe has been passed by the bird.
     * 
     * @return true if pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Mark the pipe as passed.
     * This is called when the bird successfully passes through the pipes.
     */
    public void markAsPassed() {
        this.passed = true;
    }
    
    /**
     * Check if the pipe is off-screen.
     * 
     * @return true if pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + pipeWidth < 0;
    }
}