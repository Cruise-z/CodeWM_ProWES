/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's movement and position.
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

    /**
     * Constructor to initialize the paddle with default values.
     */
    public Paddle() {
        this.x = 350; // Default x position
        this.y = 550; // Default y position
        this.width = 100; // Default width
        this.height = 10; // Default height
        this.speed = 10; // Default speed
    }

    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        // Ensure paddle doesn't go off the left edge of the screen
        if (x > 0) {
            x -= speed;
        }
    }

    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        // Ensure paddle doesn't go off the right edge of the screen
        if (x < 800 - width) {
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