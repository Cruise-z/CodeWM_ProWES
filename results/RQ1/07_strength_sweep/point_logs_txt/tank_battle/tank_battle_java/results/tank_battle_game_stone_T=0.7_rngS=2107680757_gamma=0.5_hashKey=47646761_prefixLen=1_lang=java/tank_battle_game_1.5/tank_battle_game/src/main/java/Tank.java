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
    
    // Tank size
    private static final int WIDTH = 50;
    private static final int HEIGHT = 50;
    
    /**
     * Constructor initializes a tank at the specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank by a fixed amount in the current direction.
     * In a real implementation, this would include direction handling.
     */
    public void move() {
        // Simple movement - move right
        x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet instance or null if no bullet can be fired.
     *
     * @return Bullet instance if fired, otherwise null
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(x + WIDTH, y + HEIGHT / 2);
    }
    
    /**
     * Gets the current health of the tank.
     *
     * @return tank's health points
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Gets the x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the tank.
     *
     * @return tank width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the tank.
     *
     * @return tank height
     */
    public int getHeight() {
        return HEIGHT;
    }
}