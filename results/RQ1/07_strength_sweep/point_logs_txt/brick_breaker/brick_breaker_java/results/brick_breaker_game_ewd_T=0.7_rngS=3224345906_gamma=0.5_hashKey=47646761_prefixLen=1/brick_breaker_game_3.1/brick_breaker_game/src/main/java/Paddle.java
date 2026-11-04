/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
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
    
    /** Minimum X coordinate (left edge of the window) */
    private static final int MIN_X = 0;
    
    /** Maximum X coordinate (right edge of the window) */
    private static final int MAX_X = 800 - WIDTH;
    
    /**
     * Constructor for the Paddle class.
     * 
     * @param x initial X coordinate
     * @param y initial Y coordinate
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
        // For now, we'll keep the paddle stationary
    }
    
    /**
     * Gets the X coordinate of the paddle.
     * 
     * @return the X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the paddle.
     * 
     * @return the Y coordinate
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