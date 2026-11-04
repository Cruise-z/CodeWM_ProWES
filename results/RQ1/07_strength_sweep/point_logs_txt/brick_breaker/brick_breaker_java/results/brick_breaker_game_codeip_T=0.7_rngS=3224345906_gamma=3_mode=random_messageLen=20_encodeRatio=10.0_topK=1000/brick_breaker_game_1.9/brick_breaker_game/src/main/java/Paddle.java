/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private int x;
    
    /** Y coordinate of the paddle */
    private int y;
    
    /** Width of the paddle */
    private static final int WIDTH = 100;
    
    /** Height of the paddle */
    private static final int HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final int SPEED = 5;

    /**
     * Default constructor for Paddle.
     */
    public Paddle() {
        this.x = 0;
        this.y = 0;
    }

    /**
     * Sets the position of the paddle.
     *
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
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

    /**
     * Moves the paddle left.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }

    /**
     * Moves the paddle right.
     */
    public void moveRight() {
        this.x += SPEED;
    }

    /**
     * Updates the paddle position.
     * In a real implementation, this might be called from the game loop.
     */
    public void move() {
        // This method can be extended to include keyboard input handling
        // For now, it's a placeholder that could be overridden
    }
}