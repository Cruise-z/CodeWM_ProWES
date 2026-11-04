/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank constants
    private static final int SPEED = 5;
    private static final int INITIAL_HEALTH = 100;

    /**
     * Constructor initializes a tank at the specified position.
     * 
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = INITIAL_HEALTH;
    }

    /**
     * Moves the tank in the current direction.
     * In a simplified implementation, this moves the tank right.
     */
    public void move() {
        // Simplified movement - move right
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // Simplified firing - create a bullet in front of the tank
        return new Bullet(this.x + 20, this.y + 10);
    }

    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the current health of the tank.
     * 
     * @return the health value
     */
    public int getHealth() {
        return this.health;
    }
}