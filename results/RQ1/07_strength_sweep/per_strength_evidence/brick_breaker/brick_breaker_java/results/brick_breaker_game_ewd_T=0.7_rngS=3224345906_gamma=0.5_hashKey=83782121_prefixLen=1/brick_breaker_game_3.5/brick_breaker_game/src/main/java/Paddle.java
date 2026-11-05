/**
 * Paddle class represents the paddle controlled by the player in the Brick Breaker game.
 * It handles the movement of the paddle based on player input.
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
    
    /** Speed of the paddle movement. */
    private static final double SPEED = 5.0;

    /**
     * Constructor for the Paddle class.
     *
     * @param x initial X coordinate of the paddle
     * @param y initial Y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }

    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        this.x += SPEED;
    }

    /**
     * Updates the paddle position.
     * In a real implementation, this might include boundary checking.
     */
    public void move() {
        // Placeholder for any future movement logic
        // Currently, movement is handled by moveLeft() and moveRight()
    }

    /**
     * Gets the X coordinate of the paddle.
     *
     * @return the X coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return the Y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}