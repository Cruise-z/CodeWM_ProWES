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
     * Constructor for Tank class.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }
    
    /**
     * Moves the tank by a fixed amount in the current direction.
     * This is a simplified implementation - in a real game, this would
     * involve more complex movement logic including velocity and direction.
     */
    public void move() {
        // Simple movement - move right by 10 units
        this.x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if fired successfully, null otherwise
     */
    public Bullet fire() {
        // Create a new bullet at the tank's current position
        // Bullet moves in the same direction as the tank (right)
        return new Bullet(this.x, this.y);
    }
    
    // Getters for tank properties
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public int getHealth() {
        return health;
    }
}