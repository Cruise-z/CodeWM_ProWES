/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's center. */
    private double x;
    
    /** Y coordinate of the paddle's center. */
    private double y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 15;
    
    /** Speed at which the paddle moves. */
    private static final int MOVE_SPEED = 10;
    
    /**
     * Constructs a new Paddle at the specified position.
     *
     * @param x X coordinate of the paddle's center
     * @param y Y coordinate of the paddle's center
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle left or right based on the input direction.
     * The paddle stays within the game boundaries.
     *
     * @param direction Direction to move (-1 for left, 1 for right, 0 for no movement)
     */
    public void move(int direction) {
        // Calculate new x position
        double newX = x + direction * MOVE_SPEED;
        
        // Ensure paddle stays within game boundaries
        if (newX - WIDTH / 2 >= 0 && newX + WIDTH / 2 <= 800) {
            x = newX;
        }
    }
    
    /**
     * Moves the paddle to the left.
     */
    public void moveLeft() {
        move(-1);
    }
    
    /**
     * Moves the paddle to the right.
     */
    public void moveRight() {
        move(1);
    }
    
    /**
     * Gets the current X coordinate of the paddle's center.
     *
     * @return X coordinate of the paddle's center
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the current Y coordinate of the paddle's center.
     *
     * @return Y coordinate of the paddle's center
     */
    public double getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return Width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return Height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }
}