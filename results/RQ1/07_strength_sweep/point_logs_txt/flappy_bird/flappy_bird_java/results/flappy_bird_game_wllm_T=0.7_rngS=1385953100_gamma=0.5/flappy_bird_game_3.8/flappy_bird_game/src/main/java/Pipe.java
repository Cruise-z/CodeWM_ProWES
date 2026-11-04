/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
 * It handles the pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default x-coordinate position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_PIPE_SPEED = 3;
    
    /** Default height of the pipe */
    private static final int DEFAULT_PIPE_HEIGHT = 300;
    
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Default y-coordinate position of the top pipe */
    private static final int DEFAULT_TOP_PIPE_Y = 0;
    
    /** Default y-coordinate position of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_Y = 400;
    
    /** Current x-coordinate position of the pipe */
    private int xPosition;
    
    /** Gap size between top and bottom pipes */
    private int gapSize;
    
    /** Speed at which pipes move horizontally */
    private int pipeSpeed;
    
    /** Height of the pipe */
    private int pipeHeight;
    
    /** Width of the pipe */
    private int pipeWidth;
    
    /** Y-coordinate position of the top pipe */
    private int topPipeY;
    
    /** Y-coordinate position of the bottom pipe */
    private int bottomPipeY;

    /**
     * Constructor initializes the pipe at default position.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.pipeSpeed = DEFAULT_PIPE_SPEED;
        this.pipeHeight = DEFAULT_PIPE_HEIGHT;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
        this.topPipeY = DEFAULT_TOP_PIPE_Y;
        this.bottomPipeY = DEFAULT_BOTTOM_PIPE_Y;
    }

    /**
     * Moves the pipe horizontally by updating its x-position.
     * This method should be called each frame to animate the pipe movement.
     */
    public void move() {
        this.xPosition -= this.pipeSpeed;
    }

    /**
     * Generates a new pipe with random gap position.
     * The gap position is randomly chosen between the top and bottom of the screen.
     * 
     * @param screenHeight The height of the game screen
     */
    public void generate(int screenHeight) {
        // Generate a random gap position between 50 and screenHeight - 50 - gapSize
        int minGapPosition = 50;
        int maxGapPosition = screenHeight - 50 - this.gapSize;
        int randomGapPosition = minGapPosition + (int)(Math.random() * (maxGapPosition - minGapPosition));
        
        this.topPipeY = randomGapPosition;
        this.bottomPipeY = randomGapPosition + this.gapSize;
    }

    /**
     * Gets the current x-coordinate position of the pipe.
     *
     * @return The x-coordinate position
     */
    public int getXPosition() {
        return this.xPosition;
    }

    /**
     * Gets the gap size between top and bottom pipes.
     *
     * @return The gap size
     */
    public int getGapSize() {
        return this.gapSize;
    }

    /**
     * Gets the speed at which pipes move horizontally.
     *
     * @return The pipe speed
     */
    public int getPipeSpeed() {
        return this.pipeSpeed;
    }

    /**
     * Gets the height of the pipe.
     *
     * @return The pipe height
     */
    public int getPipeHeight() {
        return this.pipeHeight;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return The pipe width
     */
    public int getPipeWidth() {
        return this.pipeWidth;
    }

    /**
     * Gets the y-coordinate position of the top pipe.
     *
     * @return The top pipe y-coordinate
     */
    public int getTopPipeY() {
        return this.topPipeY;
    }

    /**
     * Gets the y-coordinate position of the bottom pipe.
     *
     * @return The bottom pipe y-coordinate
     */
    public int getBottomPipeY() {
        return this.bottomPipeY;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return this.xPosition + this.pipeWidth < 0;
    }
}