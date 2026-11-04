/**
 * Represents a pipe obstacle in the Flappy Bird game.
 * This class handles pipe generation, movement, and positioning.
 */
public class Pipe {
    
    /** The x-coordinate of the pipe */
    private double xPosition;
    
    /** The gap size between top and bottom pipes */
    private static final int GAP_SIZE = 150;
    
    /** The width of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /** The speed at which pipes move from right to left */
    private static final double PIPE_SPEED = 3.0;
    
    /** The height of the top pipe */
    private int topPipeHeight;
    
    /** The height of the bottom pipe */
    private int bottomPipeHeight;
    
    /** Whether the pipe has passed the bird (used for scoring) */
    private boolean passedBird;
    
    /**
     * Constructs a new Pipe object at the specified x-position.
     * The pipe heights are randomly generated.
     * 
     * @param xPosition the initial x-coordinate of the pipe
     */
    public Pipe(double xPosition) {
        this.xPosition = xPosition;
        this.passedBird = false;
        generate();
    }
    
    /**
     * Updates the pipe's position by moving it to the left.
     * This simulates the pipe moving towards the bird.
     */
    public void move() {
        xPosition -= PIPE_SPEED;
    }
    
    /**
     * Generates new random heights for the top and bottom pipes.
     * Ensures that the gap remains constant and that pipes don't go off-screen.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 300)
        this.topPipeHeight = 50 + (int)(Math.random() * 250);
        this.bottomPipeHeight = 600 - topPipeHeight - GAP_SIZE;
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
     * Gets the current x-coordinate of the pipe.
     * 
     * @return the x-coordinate
     */
    public double getXPosition() {
        return xPosition;
    }
    
    /**
     * Gets the height of the top pipe.
     * 
     * @return the top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }
    
    /**
     * Gets the height of the bottom pipe.
     * 
     * @return the bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }
    
    /**
     * Gets the gap size between the pipes.
     * 
     * @return the gap size
     */
    public static int getGapSize() {
        return GAP_SIZE;
    }
    
    /**
     * Gets the width of the pipe.
     * 
     * @return the pipe width
     */
    public static int getPipeWidth() {
        return PIPE_WIDTH;
    }
    
    /**
     * Checks if the bird has passed this pipe for scoring purposes.
     * 
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassedBird() {
        return passedBird;
    }
    
    /**
     * Marks that the bird has passed this pipe.
     */
    public void setPassedBird() {
        this.passedBird = true;
    }
}