/**
 * Pipe class represents the pipe entities in the Flappy Bird game.
 * It handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default width of the pipes */
    private static final int PIPE_WIDTH = 80;
    
    /** Default speed at which pipes move */
    private static final int PIPE_SPEED = 3;
    
    /** Default height of the top pipe */
    private static final int TOP_PIPE_HEIGHT = 300;
    
    /** Default x position of the pipe */
    private static final int DEFAULT_X_POSITION = 800;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Width of the pipes */
    private int width;
    
    /** Speed of the pipes */
    private int speed;
    
    /**
     * Constructor initializes the pipe with default values.
     */
    public Pipe() {
        this.xPosition = DEFAULT_X_POSITION;
        this.topPipeHeight = TOP_PIPE_HEIGHT;
        this.gap = DEFAULT_GAP;
        this.width = PIPE_WIDTH;
        this.speed = PIPE_SPEED;
    }
    
    /**
     * Move the pipe to the left based on its speed.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generate a new pipe with random height for the top pipe.
     * The bottom pipe height is calculated based on the gap and screen height.
     */
    public void generate() {
        // Reset to default position
        xPosition = DEFAULT_X_POSITION;
        
        // Generate a random height for the top pipe (between 50 and 350)
        topPipeHeight = 50 + (int)(Math.random() * 300);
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
     * Get the gap between the top and bottom pipes.
     *
     * @return gap between pipes
     */
    public int getGap() {
        return gap;
    }
    
    /**
     * Get the width of the pipes.
     *
     * @return width of the pipes
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Check if the pipe has moved off the screen to the left.
     *
     * @return true if pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }
}