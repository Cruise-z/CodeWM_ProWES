/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** Default width of the paddle. */
    private static final int DEFAULT_WIDTH = 100;
    
    /** Default height of the paddle. */
    private static final int DEFAULT_HEIGHT = 20;
    
    /** Default x position of the paddle. */
    private static final int DEFAULT_X = 350;
    
    /** Default y position of the paddle. */
    private static final int DEFAULT_Y = 550;
    
    /** Width of the paddle. */
    private int width;
    
    /** Height of the paddle. */
    private int height;
    
    /** X coordinate of the paddle's position. */
    private int x;
    
    /** Y coordinate of the paddle's position. */
    private int y;
    
    /** Speed at which the paddle moves. */
    private int speed;

    /**
     * Constructs a new Paddle with default properties.
     */
    public Paddle() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.speed = 10;
    }

    /**
     * Moves the paddle left or right based on the direction parameter.
     * This method would be called during each game update cycle.
     */
    public void move() {
        // In a full implementation, this would handle actual movement
        // For now, we just simulate the method signature as per the design
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width of the paddle
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height of the paddle
     */
    public int getHeight() {
        return height;
    }

    /**
     * Gets the x coordinate of the paddle's position.
     *
     * @return the x coordinate of the paddle's position
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the paddle's position.
     *
     * @return the y coordinate of the paddle's position
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the speed of the paddle.
     *
     * @return the speed of the paddle
     */
    public int getSpeed() {
        return speed;
    }
}