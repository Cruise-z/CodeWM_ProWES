/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the paddle's movement and position.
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
     * Constructor for the Paddle class.
     * Initializes the paddle at the specified position.
     *
     * @param x the x-coordinate of the paddle
     * @param y the y-coordinate of the paddle
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle horizontally.
     * This method should be called every frame to update the paddle's position.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll just keep the paddle in place
    }
    
    /**
     * Gets the x-coordinate of the paddle.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the paddle.
     *
     * @return the y-coordinate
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
}