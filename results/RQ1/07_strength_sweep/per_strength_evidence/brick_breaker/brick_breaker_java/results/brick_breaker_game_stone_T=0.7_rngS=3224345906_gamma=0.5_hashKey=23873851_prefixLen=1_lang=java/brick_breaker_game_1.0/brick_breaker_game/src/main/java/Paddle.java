/**
 * Paddle class represents the paddle that the player controls.
 * The paddle moves horizontally at the bottom of the screen.
 */
public class Paddle {
    /** The x-coordinate of the paddle's position. */
    private double x;
    
    /** The y-coordinate of the paddle's position. */
    private double y;
    
    /** The width of the paddle. */
    private double width;
    
    /** The height of the paddle. */
    private double height;
    
    /** The speed at which the paddle moves. */
    private double speed;

    /**
     * Constructor to initialize the paddle with default values.
     */
    public Paddle() {
        this.x = 300; // Default x position
        this.y = 550; // Default y position (near bottom of screen)
        this.width = 100; // Default width
        this.height = 10; // Default height
        this.speed = 5; // Default speed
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
     * Moves the paddle based on the input direction.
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
    public double getX() {
        return this.x;
    }

    /**
     * Gets the y-coordinate of the paddle.
     * 
     * @return the y-coordinate
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the width of the paddle.
     * 
     * @return the width
     */
    public double getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the paddle.
     * 
     * @return the height
     */
    public double getHeight() {
        return this.height;
    }
}