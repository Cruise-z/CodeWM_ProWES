/**
 * Pipe class represents the pipes in the Flappy Bird game.
 * This class handles pipe generation, movement, and positioning.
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
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between the top and bottom pipes */
    private final int gap;
    /** Speed of the pipes */
    private final int speed;
    /** Width of the pipes */
    private final int pipeWidth;
    /** Height of the pipes */
    private final int pipeHeight;
    /** X position where pipes start */
    private final int pipeStartX;
    
    /**
     * Constructor for Pipe class with default values.
     */
    public Pipe() {
        this(DEFAULT_GAP, DEFAULT_SPEED, PIPE_WIDTH, PIPE_HEIGHT, PIPE_START_X);
    }
    
    /**
     * Constructor for Pipe class with custom parameters.
     * 
     * @param gap Gap between top and bottom pipes
     * @param speed Speed of the pipes
     * @param pipeWidth Width of the pipes
     * @param pipeHeight Height of the pipes
     * @param pipeStartX X position where pipes start
     */
    public Pipe(int gap, int speed, int pipeWidth, int pipeHeight, int pipeStartX) {
        this.gap = gap;
        this.speed = speed;
        this.pipeWidth = pipeWidth;
        this.pipeHeight = pipeHeight;
        this.pipeStartX = pipeStartX;
        this.xPosition = pipeStartX;
        generate();
    }
    
    /**
     * Move the pipes to the left.
     * Updates the x position based on the pipe speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generate new pipes with random heights.
     * This method sets random heights for the top and bottom pipes,
     * ensuring they don't go outside the screen boundaries.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 250
        int topHeight = 50 + (int)(Math.random() * 200);
        
        // Calculate bottom pipe height based on top pipe height and gap
        this.topPipeHeight = topHeight;
        this.bottomPipeHeight = pipeHeight - topHeight - gap;
        
        // Reset x position to starting position
        this.xPosition = pipeStartX;
    }
    
    /**
     * Check if the pipe has moved off the screen to the left.
     * 
     * @return true if pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + pipeWidth < 0;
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
     * Get the width of the pipes.
     * 
     * @return width of the pipes
     */
    public int getPipeWidth() {
        return pipeWidth;
    }
}