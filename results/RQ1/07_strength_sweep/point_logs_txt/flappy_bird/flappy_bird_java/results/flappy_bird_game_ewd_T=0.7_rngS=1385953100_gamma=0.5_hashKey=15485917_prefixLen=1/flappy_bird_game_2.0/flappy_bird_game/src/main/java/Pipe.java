/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation logic.
 */
public class Pipe {
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The gap size between the top and bottom pipes. */
    private static final int GAP_SIZE = 150;
    
    /** The width of the pipe. */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move from right to left. */
    private static final double PIPE_SPEED = 3.0;
    
    /** The height of the top pipe. */
    private int topPipeHeight;
    
    /** The height of the bottom pipe. */
    private int bottomPipeHeight;
    
    /** The minimum height for a pipe. */
    private static final int MIN_PIPE_HEIGHT = 50;
    
    /** The maximum height for a pipe. */
    private static final int MAX_PIPE_HEIGHT = 300;

    /**
     * Constructs a new Pipe object at the specified x position.
     * @param xPosition The initial x-coordinate of the pipe.
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        generate();
    }

    /**
     * Updates the pipe's position by moving it to the left.
     * This method should be called each frame to animate the pipe.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }

    /**
     * Generates new pipe heights for the top and bottom pipes.
     * The gap between them remains constant while their individual heights vary.
     */
    public void generate() {
        // Generate a random height for the top pipe
        this.topPipeHeight = MIN_PIPE_HEIGHT + 
            (int)(Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT));
        
        // Calculate the bottom pipe height based on the gap and screen height
        this.bottomPipeHeight = 400 - topPipeHeight - GAP_SIZE;
    }

    /**
     * Gets the current x-coordinate of the pipe.
     * @return The x-position of the pipe.
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the height of the top pipe.
     * @return The height of the top pipe.
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the height of the bottom pipe.
     * @return The height of the bottom pipe.
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Gets the width of the pipe.
     * @return The width of the pipe.
     */
    public int getWidth() {
        return PIPE_WIDTH;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     * @return true if the pipe is off-screen, false otherwise.
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }
}