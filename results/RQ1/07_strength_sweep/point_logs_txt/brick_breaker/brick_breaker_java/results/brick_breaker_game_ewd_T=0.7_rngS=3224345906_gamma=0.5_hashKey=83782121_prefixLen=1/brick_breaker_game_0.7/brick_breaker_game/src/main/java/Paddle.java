/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle's center. */
    private float x;
    
    /** Y coordinate of the paddle's center. */
    private float y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 15;
    
    /** Speed of paddle movement. */
    private static final int MOVE_SPEED = 5;

    /**
     * Constructor for the Paddle class.
     *
     * @param x initial X coordinate of the paddle
     * @param y initial Y coordinate of the paddle
     */
    public Paddle(float x, float y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the paddle based on its current position and speed.
     * This method would typically be called in the game loop.
     */
    public void move() {
        // In a full implementation, this would handle input from the user
        // For now, we'll leave it as a placeholder
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return the X coordinate
     */
    public float getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return the Y coordinate
     */
    public float getY() {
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