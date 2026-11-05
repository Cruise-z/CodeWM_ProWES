/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles the pipe's movement and generation logic.
 */
public class Pipe {
    /** The x-coordinate of the pipe. */
    private double xPosition;
    
    /** The y-coordinate of the top pipe. */
    private double topPipeY;
    
    /** The height of the top pipe. */
    private double topPipeHeight;
    
    /** The y-coordinate of the bottom pipe. */
    private double bottomPipeY;
    
    /** The height of the bottom pipe. */
    private double bottomPipeHeight;
    
    /** The width of the pipes. */
    private static final int PIPE_WIDTH = 50;
    
    /** The gap between the top and bottom pipes. */
    private static final int PIPE_GAP = 150;
    
    /** The speed at which pipes move from right to left. */
    private static final double PIPE_SPEED = 3.0;
    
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
     * Generates new random pipe heights for the top and bottom pipes.
     * This method ensures that the pipes fit within the game window
     * and maintain a consistent gap.
     */
    public void generate() {
        // Generate a random height for the top pipe
        topPipeHeight = MIN_PIPE_HEIGHT + Math.random() * (MAX_PIPE_HEIGHT - MIN_PIPE_HEIGHT);
        
        // Calculate the bottom pipe's height and y-position
        bottomPipeHeight = 400 - topPipeHeight - PIPE_GAP;
        bottomPipeY = topPipeHeight + PIPE_GAP;
        
        // Set the top pipe's y-position to 0
        topPipeY = 0;
    }

    /**
     * Checks if the pipe has moved off the left side of the screen.
     * @return true if the pipe is off-screen, false otherwise.
     */
    public boolean isOffScreen() {
        return xPosition + PIPE_WIDTH < 0;
    }

    /**
     * Gets the x-coordinate of the pipe.
     * @return The x-position of the pipe.
     */
    public double getXPosition() {
        return xPosition;
    }

    /**
     * Gets the y-coordinate of the top pipe.
     * @return The y-position of the top pipe.
     */
    public double getTopPipeY() {
        return topPipeY;
    }

    /**
     * Gets the height of the top pipe.
     * @return The height of the top pipe.
     */
    public double getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the y-coordinate of the bottom pipe.
     * @return The y-position of the bottom pipe.
     */
    public double getBottomPipeY() {
        return bottomPipeY;
    }

    /**
     * Gets the height of the bottom pipe.
     * @return The height of the bottom pipe.
     */
    public double getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Gets the width of the pipes.
     * @return The width of the pipes.
     */
    public static int getPipeWidth() {
        return PIPE_WIDTH;
    }
}