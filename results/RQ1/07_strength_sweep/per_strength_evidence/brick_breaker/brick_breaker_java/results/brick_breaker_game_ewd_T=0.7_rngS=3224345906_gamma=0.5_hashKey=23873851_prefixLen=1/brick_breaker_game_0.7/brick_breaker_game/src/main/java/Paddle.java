/**
 * Paddle class represents the paddle that the player controls.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private int x;
    
    /** The y-coordinate of the paddle's position. */
    private int y;
    
    /** The width of the paddle. */
    private int width;
    
    /** The height of the paddle. */
    private int height;
    
    /** The speed at which the paddle moves. */
    private int speed;

    /**
     * Constructor to initialize the paddle with default values.
     */
    public Paddle() {
        this.x = 350;      // Default x position
        this.y = 550;      // Default y position
        this.width = 100;  // Default width
        this.height = 10;  // Default height
        this.speed = 5;    // Default speed
    }

    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        this.x -= this.speed;
    }

    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.x += this.speed;
    }

    /**
     * Moves the paddle based on input direction.
     * 
     * @param direction the direction to move ('left' or 'right')
     */
    public void move(String direction) {
        if ("left".equals(direction)) {
            moveLeft();
        } else if ("right".equals(direction)) {
            moveRight();
        }
    }

    /**
     * Gets the x-coordinate of the paddle.
     * 
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the paddle.
     * 
     * @return the y-coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the width of the paddle.
     * 
     * @return the width
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the paddle.
     * 
     * @return the height
     */
    public int getHeight() {
        return this.height;
    }
}