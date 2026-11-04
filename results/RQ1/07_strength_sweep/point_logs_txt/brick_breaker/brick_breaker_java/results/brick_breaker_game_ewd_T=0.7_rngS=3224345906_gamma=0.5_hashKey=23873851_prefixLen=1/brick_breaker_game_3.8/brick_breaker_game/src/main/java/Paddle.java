/**
 * Paddle class represents the player-controlled paddle in the Brick Breaker game.
 * It handles the movement of the paddle based on user input.
 */
public class Paddle {
    /** X coordinate of the paddle's position. */
    private int x;
    
    /** Y coordinate of the paddle's position. */
    private int y;
    
    /** Width of the paddle. */
    private static final int WIDTH = 100;
    
    /** Height of the paddle. */
    private static final int HEIGHT = 20;
    
    /** Speed at which the paddle moves. */
    private static final int SPEED = 5;
    
    /** Minimum x position (left boundary). */
    private static final int MIN_X = 0;
    
    /** Maximum x position (right boundary). */
    private static final int MAX_X = 800 - WIDTH; // Assuming window width is 800
    
    /**
     * Constructor for the Paddle class.
     *
     * @param x initial x position of the paddle
     * @param y initial y position of the paddle
     */
    public Paddle(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the paddle horizontally.
     * The paddle moves left or right based on the direction parameter.
     *
     * @param direction -1 for left, 1 for right, 0 for no movement
     */
    public void move(int direction) {
        // Calculate new x position
        int newX = x + (direction * SPEED);
        
        // Ensure paddle stays within boundaries
        if (newX < MIN_X) {
            x = MIN_X;
        } else if (newX > MAX_X) {
            x = MAX_X;
        } else {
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
     * Gets the current x position of the paddle.
     *
     * @return x position of the paddle
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y position of the paddle.
     *
     * @return y position of the paddle
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the paddle.
     *
     * @return width of the paddle
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the paddle.
     *
     * @return height of the paddle
     */
    public int getHeight() {
        return HEIGHT;
    }
}