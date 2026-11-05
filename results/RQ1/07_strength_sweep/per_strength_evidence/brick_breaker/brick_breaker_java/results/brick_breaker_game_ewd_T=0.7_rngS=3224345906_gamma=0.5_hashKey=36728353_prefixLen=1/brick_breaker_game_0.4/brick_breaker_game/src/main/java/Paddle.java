/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private int x;
    
    /** Y coordinate of the paddle */
    private int y;
    
    /** Width of the paddle */
    private int width;
    
    /** Height of the paddle */
    private int height;
    
    /** Speed of the paddle movement */
    private int speed;
    
    /** Default x position */
    private static final int DEFAULT_X = 350;
    
    /** Default y position */
    private static final int DEFAULT_Y = 550;
    
    /** Default width */
    private static final int DEFAULT_WIDTH = 100;
    
    /** Default height */
    private static final int DEFAULT_HEIGHT = 10;
    
    /** Default speed */
    private static final int DEFAULT_SPEED = 5;
    
    /**
     * Constructor for Paddle class.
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
     * Moves the paddle.
     * This method would typically be called every frame to update the paddle's position.
     */
    public void move() {
        // In a real implementation, this might check for input keys
        // For now, we'll just keep it simple
    }
    
    /**
     * Gets the x coordinate of the paddle.
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}