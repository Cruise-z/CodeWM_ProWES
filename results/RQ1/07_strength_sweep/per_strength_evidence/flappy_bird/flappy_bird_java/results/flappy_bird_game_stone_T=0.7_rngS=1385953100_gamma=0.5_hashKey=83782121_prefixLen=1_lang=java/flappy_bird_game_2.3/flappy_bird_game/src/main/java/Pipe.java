/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position management.
 */
public class Pipe {
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The height of the top pipe segment. */
    private double topPipeHeight;
    
    /** The height of the bottom pipe segment. */
    private double bottomPipeHeight;
    
    /** The gap between the top and bottom pipes. */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipe segments. */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move horizontally. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for pipe generation. */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for pipe generation. */
    private static final int MAX_PIPE_HEIGHT = 300;

    /**
     * Constructs a new Pipe object at the specified x-position.
     * Generates random heights for the top and bottom pipes.
     *
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        generate();
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * This simulates the pipe moving toward the bird.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }

    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures the pipe gap remains consistent and heights are within valid ranges.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT);
        
        // Calculate the bottom pipe height based on the gap and screen height
        this.bottomPipeHeight = 400 - topPipeHeight - PIPE_GAP;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }

    /**
     * Gets the x-coordinate of the pipe.
     *
     * @return the x-coordinate of the pipe
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the height of the top pipe segment.
     *
     * @return the height of the top pipe
     */
    public double getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the height of the bottom pipe segment.
     *
     * @return the height of the bottom pipe
     */
    public double getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Gets the width of the pipe segments.
     *
     * @return the width of the pipe
     */
    public static int getPIPE_WIDTH() {
        return PIPE_WIDTH;
    }

    /**
     * Gets the pipe gap size.
     *
     * @return the pipe gap
     */
    public static int getPIPE_GAP() {
        return PIPE_GAP;
    }
}