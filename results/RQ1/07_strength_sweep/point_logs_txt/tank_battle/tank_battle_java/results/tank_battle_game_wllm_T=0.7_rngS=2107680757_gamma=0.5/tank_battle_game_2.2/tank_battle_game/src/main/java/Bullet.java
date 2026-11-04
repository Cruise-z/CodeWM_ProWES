/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and positioning.
 */
public class Bullet {
    // Bullet's position coordinates
    private int x;
    private int y;
    
    // Bullet's velocity (pixels per frame)
    private int velocityX;
    private int velocityY;
    
    // Bullet's dimensions
    private int width;
    private int height;
    
    /**
     * Constructor for Bullet class.
     * 
     * @param x The initial x-coordinate of the bullet
     * @param y The initial y-coordinate of the bullet
     * @param velocityX The horizontal velocity of the bullet
     * @param velocityY The vertical velocity of the bullet
     */
    public Bullet(int x, int y, int velocityX, int velocityY) {
        this.x = x;
        this.y = y;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.width = 5;   // Default width
        this.height = 5;  // Default height
    }
    
    /**
     * Moves the bullet to a new position based on its velocity.
     * This method updates the bullet's x and y coordinates.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Gets the bullet's x coordinate.
     * 
     * @return The x coordinate of the bullet
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the bullet's y coordinate.
     * 
     * @return The y coordinate of the bullet
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the bullet's width.
     * 
     * @return The width of the bullet
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the bullet's height.
     * 
     * @return The height of the bullet
     */
    public int getHeight() {
        return this.height;
    }
    
    /**
     * Gets the bullet's horizontal velocity.
     * 
     * @return The horizontal velocity of the bullet
     */
    public int getVelocityX() {
        return this.velocityX;
    }
    
    /**
     * Gets the bullet's vertical velocity.
     * 
     * @return The vertical velocity of the bullet
     */
    public int getVelocityY() {
        return this.velocityY;
    }
}