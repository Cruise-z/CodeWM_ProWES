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
     * @param xPosition X position of the pipe
     */
    public Pipe(int xPosition) {
        this.xPosition = xPosition;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
        this.passedBird = false;
        this.topPipeY = generateTopPipeY();
        this.bottomPipeY = topPipeY + gapSize;
    }
    
    /**
     * Generates a random y position for the top pipe.
     * 
     * @return Y position of the top pipe
     */
    private int generateTopPipeY() {
        // Random y position for top pipe, ensuring it doesn't go off screen
        // Top pipe height is 300, so we need to ensure the gap fits within the screen
        return (int) (Math.random() * (400 - PIPE_HEIGHT - gapSize));
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     */
    public void move() {
        xPosition -= pipeSpeed;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     * 
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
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
     * Gets the flag indicating if the pipe has passed the bird.
     * 
     * @return true if pipe has passed bird, false otherwise
     */
    public boolean isPassedBird() {
        return passedBird;
    }
    
    /**
     * Sets the flag indicating if the pipe has passed the bird.
     * 
     * @param passedBird true if pipe has passed bird, false otherwise
     */
    public void setPassedBird(boolean passedBird) {
        this.passedBird = passedBird;
    }
}