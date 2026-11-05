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
    
    // Tank's movement speed
    private static final int SPEED = 5;

    /**
     * Constructor for Tank class.
     * 
     * @param x Initial x coordinate of the tank
     * @param y Initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }

    /**
     * Moves the tank one step in its current direction.
     * In this simplified implementation, we just move it right.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += SPEED;
    }

    /**
     * Makes the tank fire a bullet.
     * 
     * @return Bullet object if fired, null otherwise
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current health of the tank.
     * 
     * @return Health points
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Gets the x coordinate of the tank.
     * 
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y coordinate of the tank.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return this.y;
    }
}