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
    
    /** Speed at which the pipes move */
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
     * Moves the pipe horizontally to the left.
     * This method should be called each frame/tick to animate the pipe.
     */
    public void move() {
        xPosition -= pipeSpeed;
    }

    /**
     * Generates a new pipe with random height for the gap.
     * This method sets the positions of both top and bottom pipes.
     * 
     * @param windowHeight The height of the game window
     */
    public void generate(int windowHeight) {
        // Generate a random height for the gap position
        int gapPosition = (int) (Math.random() * (windowHeight - gapSize - 100)) + 50;
        
        // Set top pipe position and height
        this.topPipeY = gapPosition;
        this.pipeHeight = gapPosition;
        
        // Set bottom pipe position and height
        this.bottomPipeY = gapPosition + gapSize;
        this.pipeHeight = windowHeight - (gapPosition + gapSize);
    }

    /**
     * Gets the current x-coordinate position of the pipe.
     *
     * @return The x-coordinate position
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Gets the gap size between top and bottom pipes.
     *
     * @return The gap size
     */
    public int getGapSize() {
        return gapSize;
    }

    /**
     * Gets the speed at which the pipes move.
     *
     * @return The pipe speed
     */
    public int getPipeSpeed() {
        return pipeSpeed;
    }

    /**
     * Gets the height of the pipe.
     *
     * @return The pipe height
     */
    public int getPipeHeight() {
        return pipeHeight;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return The pipe width
     */
    public int getPipeWidth() {
        return pipeWidth;
    }

    /**
     * Gets the y-coordinate position of the top pipe.
     *
     * @return The top pipe y-coordinate
     */
    public int getTopPipeY() {
        return topPipeY;
    }

    /**
     * Gets the y-coordinate position of the bottom pipe.
     *
     * @return The bottom pipe y-coordinate
     */
    public int getBottomPipeY() {
        return bottomPipeY;
    }
}