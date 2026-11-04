/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning within the game.
 */
public class Pipe {
    /** Default x-coordinate position of the pipe */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default gap size between top and bottom pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** Default speed at which pipes move horizontally */
    private static final int PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int DEFAULT_TOP_PIPE_HEIGHT = 200;
    
    /** Default height of the bottom pipe */
    private static final int DEFAULT_BOTTOM_PIPE_HEIGHT = 200;
    
    /** Current x-coordinate position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Gap between the top and bottom pipes */
    private int gapSize;
    
    /** Speed at which the pipe moves */
    private int speed;

    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = DEFAULT_TOP_PIPE_HEIGHT;
        this.bottomPipeHeight = DEFAULT_BOTTOM_PIPE_HEIGHT;
        this.gapSize = DEFAULT_GAP_SIZE;
        this.speed = PIPE_SPEED;
    }

    /**
     * Move the pipe horizontally to the left.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= speed;
    }

    /**
     * Generate a new pipe with random height values.
     * This creates a new pipe with a random gap position for difficulty variation.
     */
    public void generate() {
        // Reset to default position
        xPosition = DEFAULT_X_POSITION;
        
        // Generate random height for top pipe (between 50 and 300)
        // This ensures the pipe stays within screen boundaries
        int randomTopHeight = 50 + (int)(Math.random() * 250);
        
        // Calculate bottom pipe height based on top pipe height and gap size
        topPipeHeight = randomTopHeight;
        bottomPipeHeight = 500 - randomTopHeight - gapSize;
    }

    /**
     * Get the current x-coordinate position of the pipe.
     *
     * @return The x-coordinate position
     */
    public int getXPosition() {
        return xPosition;
    }

    /**
     * Get the height of the top pipe.
     *
     * @return The height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Get the height of the bottom pipe.
     *
     * @return The height of the bottom pipe
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Get the gap size between the top and bottom pipes.
     *
     * @return The gap size
     */
    public int getGapSize() {
        return gapSize;
    }

    /**
     * Check if the pipe has moved off the screen to the left.
     *
     * @return true if pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}