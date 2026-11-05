/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private int x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private int y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 20;
    
    /** Speed of the paddle movement. */
    private static final int SPEED = 10;
    
    /**
     * Constructor initializes the paddle at the specified position.
     *
     * @param x X coordinate of the paddle's starting position
     * @param y Y coordinate of the paddle's starting position
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle based on current position and speed.
     * In a real implementation, this would be called repeatedly in a game loop
     * and respond to user input.
     */
    public void move() {
        // This method would typically respond to keyboard input in a real game
        // For this exercise, we'll keep it simple
    }
    
    /**
     * Gets the X coordinate of the paddle.
     *
     * @return X coordinate of the paddle
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     *
     * @return Y coordinate of the paddle
     */
    public int getY() {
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