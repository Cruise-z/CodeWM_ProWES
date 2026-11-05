/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position within the game.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double x;
    
    /** The y-coordinate of the top pipe */
    private double topPipeY;
    
    /** The height of the top pipe */
    private double topPipeHeight;
    
    /** The y-coordinate of the bottom pipe */
    private double bottomPipeY;
    
    /** The height of the bottom pipe */
    private double bottomPipeHeight;
    
    /** The width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** The gap between top and bottom pipes */
    private static final int PIPE_GAP = 150;
    
    /** The speed at which pipes move horizontally */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for pipes */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for pipes */
    private static final int MAX_PIPE_HEIGHT = 300;

    /**
     * Constructs a new Pipe at the specified x-coordinate.
     * Generates random heights for the top and bottom pipes.
     *
     * @param x the initial x-coordinate of the pipe
     */
    public Pipe(double x) {
        this.x = x;
        generate();
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * If the pipe moves off-screen, it regenerates at the right edge.
     */
    public void move() {
        x -= PIPE_SPEED;
        
        // If pipe moves off screen, regenerate it
        if (x < -PIPE_WIDTH) {
            generate();
            x = 800; // Reset to right edge of screen
        }
    }

    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures the gap between pipes remains consistent and pipes stay within bounds.
     */
    public void generate() {
        // Generate a random height for the top pipe
        int topPipeRandomHeight = MIN_PIPE_HEIGHT + 
                                  (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        
        // Calculate the height of the bottom pipe based on the gap
        int bottomPipeHeight = 400 - topPipeRandomHeight - PIPE_GAP;
        
        // Ensure the bottom pipe height is valid
        if (bottomPipeHeight < MIN_PIPE_HEIGHT) {
            bottomPipeHeight = MIN_PIPE_HEIGHT;
            topPipeRandomHeight = 400 - bottomPipeHeight - PIPE_GAP;
        }
        
        this.topPipeHeight = topPipeRandomHeight;
        this.bottomPipeHeight = bottomPipeHeight;
        this.topPipeY = 0;
        this.bottomPipeY = topPipeRandomHeight + PIPE_GAP;
    }

    /**
     * Gets the x-coordinate of the pipe.
     *
     * @return the x-coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the top pipe.
     *
     * @return the y-coordinate of the top pipe
     */
    public double getTopPipeY() {
        return topPipeY;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return the height of the top pipe
     */
    public double getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the y-coordinate of the bottom pipe.
     *
     * @return the y-coordinate of the bottom pipe
     */
    public double getBottomPipeY() {
        return bottomPipeY;
    }

    /**
     * Gets the height of the bottom pipe.
     *
     * @return the height of the bottom pipe
     */
    public double getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return the width of the pipe
     */
    public int getPipeWidth() {
        return PIPE_WIDTH;
    }
}