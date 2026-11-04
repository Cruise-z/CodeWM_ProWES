/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position within the game window.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final int MOVE_SPEED = 5;
    
    /** Minimum x position allowed for the paddle. */
    private static final int MIN_X = 0;
    
    /** Maximum x position allowed for the paddle. */
    private static final int MAX_X = 800 - WIDTH;

    /**
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x initial x coordinate of the paddle
     * @param y initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle to the left.
     * Ensures the paddle doesn't move outside the game window.
     */
    public void moveLeft() {
        this.x = Math.max(MIN_X, this.x - MOVE_SPEED);
    }

    /**
     * Moves the paddle to the right.
     * Ensures the paddle doesn't move outside the game window.
     */
    public void moveRight() {
        this.x = Math.min(MAX_X, this.x + MOVE_SPEED);
    }

    /**
     * Gets the current x coordinate of the paddle.
     *
     * @return x coordinate of the paddle
     */
    public double getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the paddle.
     *
     * @return y coordinate of the paddle
     */
    public double getY() {
        return this.y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }

    /**
     * Checks if a point is inside the paddle.
     * Used for collision detection.
     *
     * @param pointX x coordinate of the point to check
     * @param pointY y coordinate of the point to check
     * @return true if the point is inside the paddle, false otherwise
     */
    public boolean contains(double pointX, double pointY) {
        return pointX >= this.x && pointX <= this.x + WIDTH && 
               pointY >= this.y && pointY <= this.y + HEIGHT;
    }
}