/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** The x-coordinate of the paddle */
    private int x;
    
    /** The y-coordinate of the paddle */
    private int y;
    
    /** The width of the paddle */
    private static final int WIDTH = 100;
    
    /** The height of the paddle */
    private static final int HEIGHT = 20;
    
    /** The speed at which the paddle moves */
    private static final int SPEED = 10;
    
    /**
     * Constructor for the Paddle class.
     * 
     * @param x the initial x-coordinate of the paddle
     * @param y the initial y-coordinate of the paddle
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle.
     * This method updates the paddle's position based on its current velocity.
     * In a real implementation, this would be called from the game loop.
     */
    public void move() {
        // In a real implementation, this would handle input and move the paddle
        // For now, we'll just keep it in place
    }
    
    /**
     * Gets the x-coordinate of the paddle.
     * 
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the paddle.
     * 
     * @return the y-coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the paddle.
     * 
     * @return the width
     */
    public int getWidth() {
        return this.WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     * 
     * @return the height
     */
    public int getHeight() {
        return this.HEIGHT;
    }
}