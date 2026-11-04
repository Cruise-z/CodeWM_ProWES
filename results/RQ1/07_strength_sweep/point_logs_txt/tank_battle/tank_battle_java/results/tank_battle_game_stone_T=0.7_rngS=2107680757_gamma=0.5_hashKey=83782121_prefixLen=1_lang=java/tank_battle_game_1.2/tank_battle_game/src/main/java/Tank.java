/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank position
    private int x;
    private int y;
    
    // Tank health
    private int health;
    
    // Tank dimensions
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;
    
    /**
     * Constructor initializes a tank at the specified position.
     * 
     * @param x The initial x coordinate of the tank
     * @param y The initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank by updating its position.
     * In a real implementation, this would include more complex movement logic.
     */
    public void move() {
        // Simple movement: move right by 1 unit
        x += 1;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(x + WIDTH, y + HEIGHT / 2);
    }
    
    /**
     * Gets the x coordinate of the tank.
     * 
     * @return The x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     * 
     * @return The y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the tank.
     * 
     * @return The width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the tank.
     * 
     * @return The height
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Gets the health of the tank.
     * 
     * @return The health value
     */
    public int getHealth() {
        return health;
    }
}