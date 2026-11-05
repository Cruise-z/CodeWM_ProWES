/**
 * Paddle class represents the paddle that the player controls in the Brick Breaker game.
 * The paddle moves horizontally at the bottom of the screen.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private int x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private int y;
    
    /** Width of the paddle. */
    private int width;
    
    /** Height of the paddle. */
    private int height;
    
    /** Speed at which the paddle moves. */
    private int speed;
    
    /** Default x coordinate for the paddle. */
    private static final int DEFAULT_X = 300;
    
    /** Default y coordinate for the paddle. */
    private static final int DEFAULT_Y = 550;
    
    /** Default width of the paddle. */
    private static final int DEFAULT_WIDTH = 100;
    
    /** Default height of the paddle. */
    private static final int DEFAULT_HEIGHT = 10;
    
    /** Default speed of the paddle. */
    private static final int DEFAULT_SPEED = 5;
    
    /**
     * Constructor for the Paddle class.
     * Initializes the paddle with default values.
     */
    public Paddle() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.speed = DEFAULT_SPEED;
    }
    
    /**
     * Moves the paddle based on its current position and speed.
     * This method would typically be called in the game loop to update the paddle's position.
     */
    public void move() {
        // In a full implementation, this would handle input to move the paddle
        // For now, we just keep the paddle in a fixed position
        // In a real game, this would be controlled by keyboard input
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}