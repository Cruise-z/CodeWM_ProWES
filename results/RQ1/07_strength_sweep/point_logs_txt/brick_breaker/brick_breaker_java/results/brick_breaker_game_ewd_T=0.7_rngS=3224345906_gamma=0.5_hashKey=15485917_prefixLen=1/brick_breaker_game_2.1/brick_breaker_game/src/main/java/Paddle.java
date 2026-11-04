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
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 10;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;
    
    /**
     * Constructor initializes the paddle at the specified position.
     *
     * @param x the initial x coordinate of the paddle
     * @param y the initial y coordinate of the paddle
     */
    public Paddle(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle horizontally based on its current position.
     * This method would typically be called in the game loop to update the paddle's position.
     */
    public void move() {
        // In a real implementation, this would handle input from the user
        // For now, we'll just keep it simple and assume it moves left or right
        // based on some condition or input mechanism
        
        // Example movement logic (this would need to be connected to input in a full implementation)
        // For demonstration purposes, we'll just keep it at a fixed position
        // In a real game, this would respond to keyboard input or mouse movement
    }
    
    /**
     * Gets the x coordinate of the paddle.
     *
     * @return the x coordinate
     */
    public double getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the paddle.
     *
     * @return the y coordinate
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