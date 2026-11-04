/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * Handles pipe generation, movement, and position management.
 */
public class Pipe {
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The height of the top pipe. */
    private int topPipeHeight;
    
    /** The gap between the top and bottom pipes. */
    private static final int PIPE_GAP = 150;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move horizontally. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The minimum height for the top pipe. */
    private static final int MIN_TOP_PIPE_HEIGHT = 50;
    
    /** The maximum height for the top pipe. */
    private static final int MAX_TOP_PIPE_HEIGHT = 350;
    
    /** The y-coordinate of the top pipe's top edge. */
    private double topPipeTopEdge;
    
    /** The y-coordinate of the bottom pipe's top edge. */
    private double bottomPipeTopEdge;

    /**
     * Creates a new pipe at the specified x-position.
     * Generates random heights for the pipes.
     *
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        generate();
    }

    /**
     * Updates the pipe's position by moving it leftward.
     * Called each frame to animate the pipe movement.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }

    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures the pipe heights are within valid ranges and maintain the pipe gap.
     */
    public void generate() {
        // Generate a random height for the top pipe within the allowed range
        this.topPipeHeight = (int) (Math.random() * (MAX_TOP_PIPE_HEIGHT - MIN_TOP_PIPE_HEIGHT + 1)) + MIN_TOP_PIPE_HEIGHT;
        
        // Calculate the positions of the top and bottom pipes
        this.topPipeTopEdge = 0;
        this.bottomPipeTopEdge = topPipeHeight + PIPE_GAP;
    }

    /**
     * Gets the x-coordinate of the pipe.
     *
     * @return the x-coordinate
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return the height of the top pipe
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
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
     * Gets the y-coordinate of the top pipe's top edge.
     *
     * @return the y-coordinate of the top pipe's top edge
     */
    public double getTopPipeTopEdge() {
        return topPipeTopEdge;
    }

    /**
     * Gets the y-coordinate of the bottom pipe's top edge.
     *
     * @return the y-coordinate of the bottom pipe's top edge
     */
    public double getBottomPipeTopEdge() {
        return bottomPipeTopEdge;
    }

    /**
     * Checks if the pipe has moved off the screen to the left.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}