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
    
    /** Screen width boundary */
    private static final int SCREEN_WIDTH = 800;
    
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
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        if (x > 0) {
            x -= speed;
        }
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        if (x < SCREEN_WIDTH - width) {
            x += speed;
        }
    }
    
    /**
     * Moves the paddle based on input.
     * @param direction Direction to move ('left' or 'right')
     */
    public void move(String direction) {
        if ("left".equals(direction)) {
            moveLeft();
        } else if ("right".equals(direction)) {
            moveRight();
        }
    }
    
    /**
     * Gets the x coordinate of the paddle.
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     * @return width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the paddle.
     * @return height
     */
    public int getHeight() {
        return height;
    }
}