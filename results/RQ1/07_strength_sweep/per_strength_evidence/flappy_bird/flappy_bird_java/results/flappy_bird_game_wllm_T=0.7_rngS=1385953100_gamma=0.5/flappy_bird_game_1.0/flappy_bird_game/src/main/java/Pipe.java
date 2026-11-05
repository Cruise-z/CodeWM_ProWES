/**
 * Pipe class represents the pipe obstacles in the Flappy Bird game.
 * It handles the pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default width of the pipe */
    private static final int DEFAULT_WIDTH = 50;
    
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    
    /** Default speed at which pipes move */
    private static final int DEFAULT_SPEED = 3;
    
    /** Default x position where pipes start */
    private static final int DEFAULT_X_POSITION = 400;
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 600;
    
    /** Width of the pipe */
    private int width;
    
    /** Gap between top and bottom pipes */
    private int gap;
    
    /** Speed of pipe movement */
    private int speed;
    
    /** X position of the pipe */
    private int xPosition;
    
    /** Y position of the top pipe */
    private int topPipeY;
    
    /** Height of the top pipe */
    private int topPipeHeight;
    
    /** Y position of the bottom pipe */
    private int bottomPipeY;
    
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Flag indicating if the pipe has passed the bird */
    private boolean passed;
    
    /**
     * Constructor initializes the pipe with default values.
     * Generates random heights for the pipes.
     */
    public Pipe() {
        this.width = DEFAULT_WIDTH;
        this.gap = DEFAULT_GAP;
        this.speed = DEFAULT_SPEED;
        this.xPosition = DEFAULT_X_POSITION;
        this.passed = false;
        generate();
    }
    
    /**
     * Move the pipe to the left, simulating the bird's forward motion.
     * This method updates the pipe's x position on each game tick.
     */
    public void move() {
        xPosition -= speed;
    }
    
    /**
     * Generate new pipe positions.
     * Creates a random height for the top pipe and calculates the bottom pipe accordingly.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 400
        int randomTopHeight = 50 + (int)(Math.random() * 350);
        
        // Calculate the height of the bottom pipe
        this.topPipeY = 0;
        this.topPipeHeight = randomTopHeight;
        this.bottomPipeY = randomTopHeight + gap;
        this.bottomPipeHeight = GAME_HEIGHT - (randomTopHeight + gap);
        this.passed = false;
    }
    
    /**
     * Check if the pipe has moved off the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + width < 0;
    }
    
    /**
     * Check if the bird has passed the pipe.
     *
     * @param birdXPosition The x position of the bird
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean isPassed(int birdXPosition) {
        if (!passed && birdXPosition > xPosition + width) {
            passed = true;
            return true;
        }
        return false;
    }
    
    /**
     * Get the x position of the pipe.
     *
     * @return The x coordinate of the pipe
     */
    public int getXPosition() {
        return xPosition;
    }
    
    /**
     * Get the width of the pipe.
     *
     * @return The width of the pipe
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Get the y position of the top pipe.
     *
     * @return The y coordinate of the top pipe
     */
    public int getTopPipeY() {
        return topPipeY;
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
     * Get the y position of the bottom pipe.
     *
     * @return The y coordinate of the bottom pipe
     */
    public int getBottomPipeY() {
        return bottomPipeY;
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
     * Get the gap between the pipes.
     *
     * @return The gap between the pipes
     */
    public int getGap() {
        return gap;
    }
    
    /**
     * Get the speed of the pipe movement.
     *
     * @return The speed of the pipe
     */
    public int getSpeed() {
        return speed;
    }
}