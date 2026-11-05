/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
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
     * @param x the initial x coordinate of the tank
     * @param y the initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank based on its current direction.
     * In this simplified implementation, we just move the tank right.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(this.x + WIDTH, this.y + HEIGHT / 2);
    }
    
    // Getters for tank properties
    
    /**
     * Gets the x coordinate of the tank.
     * 
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     * 
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the tank.
     * 
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the tank.
     * 
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Gets the health of the tank.
     * 
     * @return the health
     */
    public int getHealth() {
        return health;
    }
}