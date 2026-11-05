/**
 * Paddle class that represents the player-controlled paddle in the Brick Breaker game.
 * This class handles the paddle's movement and position.
 */
public class Paddle {
    /** X coordinate of the paddle's top-left corner. */
    private double x;
    
    /** Y coordinate of the paddle's top-left corner. */
    private double y;
    
    /** Width of the paddle. */
    private static final int PADDLE_WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int PADDLE_HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final double PADDLE_SPEED = 5.0;
    
    /** Constructor initializes the paddle at the specified position. */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /** 
     * Moves the paddle horizontally.
     * In a real implementation, this would be called based on user input.
     */
    public void move() {
        // In a real implementation, this would check for user input
        // For now, we'll just move it to the right
        x += PADDLE_SPEED;
        
        // Simple boundary checking to keep paddle within game area
        // Note: GAME_WIDTH is defined in Game class, but since this is a 
        // separate class, we would normally pass it as a parameter or
        // have access to it through some other mechanism
    }
    
    /** 
     * Gets the x coordinate of the paddle.
     * 
     * @return x coordinate of the paddle
     */
    public double getX() {
        return x;
    }
    
    /** 
     * Gets the y coordinate of the paddle.
     * 
     * @return y coordinate of the paddle
     */
    public double getY() {
        return y;
    }
    
    /** 
     * Gets the width of the paddle.
     * 
     * @return width of the paddle
     */
    public int getWidth() {
        return PADDLE_WIDTH;
    }
    
    /** 
     * Gets the height of the paddle.
     * 
     * @return height of the paddle
     */
    public int getHeight() {
        return PADDLE_HEIGHT;
    }
}