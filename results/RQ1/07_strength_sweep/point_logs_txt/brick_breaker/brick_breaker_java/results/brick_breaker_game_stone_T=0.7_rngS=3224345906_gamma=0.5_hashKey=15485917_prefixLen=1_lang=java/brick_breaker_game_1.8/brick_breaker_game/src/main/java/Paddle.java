/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private double x;
    
    /** Y coordinate of the paddle's position. */
    private double y;
    
    /** Width of the paddle. */
    private int width;
    
    /** Height of the paddle. */
    private int height;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;

    /**
     * Constructor initializes the paddle with given position and dimensions.
     *
     * @param x      initial X coordinate
     * @param y      initial Y coordinate
     * @param width  width of the paddle
     * @param height height of the paddle
     */
    public Paddle(double x, double y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Constructor for creating a paddle with default dimensions.
     *
     * @param x initial X coordinate
     * @param y initial Y coordinate
     */
    public Paddle(double x, double y) {
        this(x, y, 100, 20);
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
     * Updates the paddle's position based on input.
     * In a real implementation, this would be called from the game loop.
     */
    public void move() {
        // This method can be extended to handle continuous movement
        // For now, it's a placeholder that could be expanded
    }

    /**
     * Gets the current X coordinate of the paddle.
     *
     * @return X coordinate
     */
    public double getX() {
        return x;
    }

    /**
     * Gets the current Y coordinate of the paddle.
     *
     * @return Y coordinate
     */
    public double getY() {
        return y;
    }

    /**
     * Gets the width of the paddle.
     *
     * @return width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the paddle.
     *
     * @return height
     */
    public int getHeight() {
        return height;
    }
}