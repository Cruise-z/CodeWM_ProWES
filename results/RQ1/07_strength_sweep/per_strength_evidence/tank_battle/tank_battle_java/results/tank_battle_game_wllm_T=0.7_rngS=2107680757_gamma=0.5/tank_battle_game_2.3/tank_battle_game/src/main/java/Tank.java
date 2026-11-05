/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank's health points
    private int health;
    
    // Tank's position coordinates
    private int x;
    private int y;
    
    // Tank's dimensions
    private int width;
    private int height;
    
    /**
     * Constructor for Tank class.
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
        this.width = 50;   // Default width
        this.height = 50;  // Default height
    }
    
    /**
     * Moves the tank to a new position.
     * This method updates the tank's x and y coordinates.
     */
    public void move() {
        // Simple movement logic - move right by 10 units
        this.x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // Create a new bullet at the tank's current position
        // Bullet starts at the center of the tank
        int bulletX = this.x + this.width / 2;
        int bulletY = this.y + this.height / 2;
        
        // Return a new bullet moving right
        return new Bullet(bulletX, bulletY, 5, 0);
    }
    
    /**
     * Gets the tank's current health.
     * 
     * @return The health points of the tank
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Gets the tank's x coordinate.
     * 
     * @return The x coordinate of the tank
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the tank's y coordinate.
     * 
     * @return The y coordinate of the tank
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the tank's width.
     * 
     * @return The width of the tank
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the tank's height.
     * 
     * @return The height of the tank
     */
    public int getHeight() {
        return this.height;
    }
}