/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position.
 */
public class Pipe {
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    /** Default gap size between top and bottom pipe */
    private static final int DEFAULT_GAP_SIZE = 150;
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    /** Default height of the pipe */
    private static final int PIPE_HEIGHT = 300;
    
    /** Current x position of the pipe */
    private int xPosition;
    /** Gap size between top and bottom pipe */
    private int gapSize;
    /** Width of the pipe */
    private int width;
    /** Speed at which the pipe moves */
    private int speed;
    /** Height of the pipe */
    private int height;
    /** Top pipe y position */
    private int topPipeY;
    /** Bottom pipe y position */
    private int bottomPipeY;
    /** Top pipe height */
    private int topPipeHeight;
    /** Bottom pipe height */
    private int bottomPipeHeight;
    /** Flag indicating if pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructs a new Pipe with default properties.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.width = PIPE_WIDTH;
        this.speed = PIPE_SPEED;
        this.height = PIPE_HEIGHT;
        this.passed = false;
        generate();
    }
    
    /**
     * Generates new pipe positions.
     * This method creates a random gap position for the pipes.
     */
    public void generate() {
        // Generate a random y position for the top pipe
        // Ensure enough space for the gap
        int maxTopHeight = height - gapSize - 100;
        int topHeight = (int) (Math.random() * maxTopHeight) + 50;
        
        this.topPipeHeight = topHeight;
        this.bottomPipeHeight = height - topHeight - gapSize;
        this.topPipeY = 0;
        this.bottomPipeY = topHeight + gapSize;
    }
    
    /**
     * Updates the pipe's position by moving it leftward.
     * This method should be called each frame to animate the pipe.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Checks if the pipe has moved off the screen.
     * 
     * @return true if pipe has moved off screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }
    
    /**
     * Checks if the bird has passed the pipe.
     * 
     * @param birdXPosition the x position of the bird
     * @return true if bird has passed the pipe, false otherwise
     */
    public boolean checkPass(int birdXPosition) {
        if (!passed && birdXPosition > xPosition + width) {
            passed = true;
            return true;
        }
        return false;
    }
    
    /**
     * Gets the current x position of the pipe.
     * 
     * @return the x position
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the gap size between top and bottom pipe.
     * 
     * @return the gap size
     */
    public int getGapSize() {
        return gapSize;
    }
    
    /**
     * Gets the width of the pipe.
     * 
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the speed of the pipe.
     * 
     * @return the speed
     */
    public int getSpeed() {
        return speed;
    }
    
    /**
     * Gets the height of the pipe.
     * 
     * @return the height
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the y position of the top pipe.
     * 
     * @return the top pipe y position
     */
    public int getTopPipeY() {
        return topPipeY;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     * 
     * @return the bottom pipe y position
     */
    public int getBottomPipeY() {
        return bottomPipeY;
    }
    
    /**
     * Gets the height of the top pipe.
     * 
     * @return the top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     * 
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets whether the pipe has been passed by the bird.
     * 
     * @return true if pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
}