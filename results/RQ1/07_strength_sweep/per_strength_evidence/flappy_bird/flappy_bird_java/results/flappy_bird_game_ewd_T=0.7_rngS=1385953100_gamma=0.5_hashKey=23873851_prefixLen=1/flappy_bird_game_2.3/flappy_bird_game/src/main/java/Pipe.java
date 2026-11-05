/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    /** Default speed at which pipes move horizontally */
    private static final int DEFAULT_SPEED = 3;
    /** Default width of the pipes */
    private static final int DEFAULT_WIDTH = 80;
    /** Default height of the pipes */
    private static final int DEFAULT_HEIGHT = 500;
    
    /** X position of the pipe */
    private double x;
    /** Y position of the top pipe */
    private double topY;
    /** Y position of the bottom pipe */
    private double bottomY;
    /** Gap between top and bottom pipes */
    private final int gap;
    /** Speed at which pipes move */
    private final int speed;
    /** Width of the pipes */
    private final int width;
    /** Height of the pipes */
    private final int height;
    /** Flag indicating if the pipe has been passed by the bird */
    private boolean passed;
    
    /**
     * Constructor for Pipe class with default values.
     */
    public Pipe() {
        this(400, DEFAULT_GAP, DEFAULT_SPEED, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructor for Pipe class with custom parameters.
     *
     * @param x         initial x position
     * @param gap       gap between top and bottom pipes
     * @param speed     speed at which pipes move
     * @param width     width of the pipes
     * @param height    height of the pipes
     */
    public Pipe(double x, int gap, int speed, int width, int height) {
        this.x = x;
        this.gap = gap;
        this.speed = speed;
        this.width = width;
        this.height = height;
        this.passed = false;
        // Initialize pipe positions
        this.topY = 0;
        this.bottomY = height + gap;
    }
    
    /**
     * Moves the pipe to the left.
     * Updates the pipe's x position based on its speed.
     */
    public void move() {
        x -= speed;
    }
    
    /**
     * Generates a new pipe with a random position for the gap.
     * The pipe's position is randomized within valid bounds.
     */
    public void generate() {
        // Reset pipe position to the right side of the screen
        this.x = 400;
        // Generate a random y position for the top pipe
        // The top pipe can range from 0 to (screen height - gap - pipe height)
        int maxTopHeight = 400 - gap - height;
        int randomTopHeight = (int) (Math.random() * maxTopHeight);
        this.topY = randomTopHeight;
        this.bottomY = randomTopHeight + height + gap;
        this.passed = false;
    }
    
    /**
     * Checks if the pipe has moved off the left side of the screen.
     *
     * @return true if the pipe is off-screen, false otherwise
     */
    public boolean isOffScreen() {
        return x + width < 0;
    }
    
    /**
     * Gets the current x position of the pipe.
     *
     * @return x position
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y position of the top pipe.
     *
     * @return top pipe y position
     */
    public double getTopY() {
        return topY;
    }
    
    /**
     * Gets the y position of the bottom pipe.
     *
     * @return bottom pipe y position
     */
    public double getBottomY() {
        return bottomY;
    }
    
    /**
     * Gets the width of the pipe.
     *
     * @return pipe width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the pipe.
     *
     * @return pipe height
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Checks if the pipe has been passed by the bird.
     *
     * @return true if the pipe has been passed, false otherwise
     */
    public boolean isPassed() {
        return passed;
    }
    
    /**
     * Marks the pipe as passed by the bird.
     */
    public void setPassed() {
        this.passed = true;
    }
}