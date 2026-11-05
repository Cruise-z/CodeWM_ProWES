/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position within the game.
 */
public class Pipe {
    /** The x-coordinate of the pipe */
    private double x;
    
    /** The gap size between top and bottom pipes */
    private static final int GAP_SIZE = 150;
    
    /** The width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move horizontally */
    private static final double PIPE_SPEED = 3.0;
    
    /** The height of the top pipe */
    private double topPipeHeight;
    
    /** The height of the bottom pipe */
    private double bottomPipeHeight;
    
    /** Whether the pipe has passed the bird */
    private boolean passed = false;

    /**
     * Constructs a new Pipe at the specified x position.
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
     * Resets the pipe's position when it moves off-screen.
     */
    public void move() {
        x -= PIPE_SPEED;
        
        // Reset pipe position when it moves off-screen
        if (x + PIPE_WIDTH < 0) {
            x = 800; // Reset to right edge of screen
            generate();
        }
    }

    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures the gap remains consistent and pipes fit within screen bounds.
     */
    public void generate() {
        // Generate a random height for the top pipe between 50 and 300
        topPipeHeight = Math.random() * 250 + 50;
        bottomPipeHeight = 600 - topPipeHeight - GAP_SIZE;
        passed = false;
    }

    /**
     * Checks if the bird has passed this pipe.
     *
     * @return true if the bird has passed the pipe, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }

    /**
     * Marks the pipe as passed by the bird.
     */
    public void markAsPassed() {
        passed = true;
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
     * Gets the width of the pipe.
     *
     * @return the width
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return the top pipe height
     */
    public double getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the height of the bottom pipe.
     *
     * @return the bottom pipe height
     */
    public double getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Gets the y-coordinate of the top pipe's bottom edge.
     *
     * @return the y-coordinate of the top pipe's bottom edge
     */
    public double getTopPipeBottomY() {
        return topPipeHeight;
    }

    /**
     * Gets the y-coordinate of the bottom pipe's top edge.
     *
     * @return the y-coordinate of the bottom pipe's top edge
     */
    public double getBottomPipeTopY() {
        return topPipeHeight + GAP_SIZE;
    }
}