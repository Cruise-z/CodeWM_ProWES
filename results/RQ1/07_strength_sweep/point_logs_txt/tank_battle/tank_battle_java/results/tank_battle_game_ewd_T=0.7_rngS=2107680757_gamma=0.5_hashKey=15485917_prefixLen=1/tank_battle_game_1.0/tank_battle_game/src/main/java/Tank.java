/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor to initialize a tank with given position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank by updating its position.
     * In a simplified implementation, moves the tank right by 10 units.
     */
    public void move() {
        // Simple movement logic - move right
        x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object or null if no bullet can be fired.
     *
     * @return Bullet object representing the fired bullet
     */
    public Bullet fire() {
        // Simplified firing logic - create a bullet at current tank position
        return new Bullet(x, y);
    }
    
    /**
     * Gets the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the current health of the tank.
     *
     * @return health value
     */
    public int getHealth() {
        return health;
    }
}