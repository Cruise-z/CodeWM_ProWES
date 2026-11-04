/**
 * Paddle class represents the paddle in the Brick Breaker game.
 * It handles the paddle's position and movement.
 */
public class Paddle {
    /** X coordinate of the paddle */
    private double x;
    
    /** Y coordinate of the paddle */
    private double y;
    
    /** Width of the paddle */
    private static final int WIDTH = 100;
    
    /** Height of the paddle */
    private static final int HEIGHT = 10;
    
    /** Speed of the paddle movement */
    private static final double SPEED = 5.0;
    
    /** Constructor to initialize the paddle at the specified position */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /** 
     * Moves the paddle based on user input.
     * In a real implementation, this would respond to keyboard input.
     * For now, it moves the paddle to a fixed position to demonstrate functionality.
     */
    public void move() {
        // In a real implementation, this would respond to keyboard input
        // For demonstration purposes, we'll move the paddle horizontally
        // This is a placeholder implementation
        this.x = Math.max(0, Math.min(800 - WIDTH, this.x));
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