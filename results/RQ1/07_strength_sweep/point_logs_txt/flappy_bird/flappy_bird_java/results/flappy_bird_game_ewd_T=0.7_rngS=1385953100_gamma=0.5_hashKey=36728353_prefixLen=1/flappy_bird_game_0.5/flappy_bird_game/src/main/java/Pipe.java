/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default height of the pipe */
    private static final int PIPE_HEIGHT = 300;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Y position of the top pipe */
    private int topPipeY;
    
    /** Y position of the bottom pipe */
    private int bottomPipeY;
    
    /** Gap between top and bottom pipes */
    private int gapSize;
    
    /** Speed of the pipe movement */
    private int pipeSpeed;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passedBird;
    
    /**
     * Constructor initializes the pipe at default position.
     * 
     * @param xPosition X position where the pipe will be generated
     */
    public Pipe(int xPosition) {
        this.xPosition = xPosition;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
        this.passedBird = false;
        
        // Generate random height for top pipe
        int topPipeHeight = (int) (Math.random() * (PIPE_HEIGHT - 100)) + 50;
        this.topPipeY = topPipeHeight - PIPE_HEIGHT;
        this.bottomPipeY = topPipeHeight + gapSize;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= pipeSpeed;
    }
    
    /**
     * Generates a new pipe at the given x position.
     * 
     * @param xPosition X position where the new pipe will be generated
     * @return New Pipe instance
     */
    public static Pipe generate(int xPosition) {
        return new Pipe(xPosition);
    }
    
    /**
     * Checks if the bird has passed the pipe.
     * 
     * @param birdXPosition X position of the bird
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean isPassedBird(int birdXPosition) {
        if (!passedBird && birdXPosition > xPosition + PIPE_WIDTH) {
            passedBird = true;
            return true;
        }
        return false;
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
     * Gets the y position of the bottom pipe.
     * 
     * @return y position of the bottom pipe
     */
    public int getBottomPipeY() {
        return bottomPipeY;
    }
    
    /**
     * Gets the width of the pipe.
     * 
     * @return width of the pipe
     */
    public int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Gets the height of the pipe.
     * 
     * @return height of the pipe
     */
    public int getPipeHeight() {
        return PIPE_HEIGHT;
    }
    
    /**
     * Gets the gap size between pipes.
     * 
     * @return gap size between pipes
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Checks if the pipe is off-screen (moved completely to the left).
     * 
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}