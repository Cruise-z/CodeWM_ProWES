/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default width of the pipes */
    private static final int PIPE_WIDTH = 50;
    
    /** Default height of the pipes */
    private static final int PIPE_HEIGHT = 300;
    
    /** Default x position where pipes start */
    private static final int PIPE_START_X = 400;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Y position of the top pipe */
    private int topPipeY;
    
    /** Y position of the bottom pipe */
    private int bottomPipeY;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Speed of the pipe movement */
    private int speed;
    
    /** Height of the pipe */
    private int pipeHeight;
    
    /** Width of the pipe */
    private int pipeWidth;
    
    /**
     * Constructor to initialize the pipe with default values.
     */
    public Pipe() {
        this.xPosition = PIPE_START_X;
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.pipeWidth = PIPE_WIDTH;
        this.pipeHeight = PIPE_HEIGHT;
        this.topPipeY = 0;
        this.bottomPipeY = 0;
    }
    
    /**
     * Generates a new pipe with random height for the top pipe.
     * The bottom pipe is positioned based on the gap and top pipe height.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 250
        int topPipeHeight = 50 + (int)(Math.random() * 200);
        
        // Set positions for top and bottom pipes
        this.topPipeY = topPipeHeight;
        this.bottomPipeY = topPipeHeight + this.gap;
    }
    
    /**
     * Moves the pipe horizontally to the left.
     * Updates the x position based on the pipe's speed.
     */
    public void move() {
        this.xPosition -= this.speed;
    }
    
    /**
     * Gets the x position of the pipe.
     *
     * @return the x position
     */
    public int getXPosition() {
        return this.xPosition;
    }
    
    /**
     * Gets the y position of the top pipe.
     *
     * @return the top pipe y position
     */
    public int getTopPipeY() {
        return this.topPipeY;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     *
     * @return the bottom pipe y position
     */
    public int getBottomPipeY() {
        return this.bottomPipeY;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return the pipe width
     */
    public int getPipeWidth() {
        return this.pipeWidth;
    }
    
    /**
     * Gets the height of the pipe.
     *
     * @return the pipe height
     */
    public int getPipeHeight() {
        return this.pipeHeight;
    }
}