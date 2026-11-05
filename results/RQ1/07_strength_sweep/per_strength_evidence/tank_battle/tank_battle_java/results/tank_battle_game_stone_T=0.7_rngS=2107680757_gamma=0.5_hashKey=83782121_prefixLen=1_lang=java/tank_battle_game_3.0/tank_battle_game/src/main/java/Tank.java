/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank dimensions
    private static final int WIDTH = 50;
    private static final int HEIGHT = 50;

    /**
     * Constructor initializes a tank at the specified position.
     * 
     * @param x The x-coordinate of the tank's position
     * @param y The y-coordinate of the tank's position
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }

    /**
     * Moves the tank to a new position based on its current direction.
     * This is a simplified movement implementation.
     */
    public void move() {
        // Simplified movement - move randomly
        this.x += (int) (Math.random() * 10) - 5;
        this.y += (int) (Math.random() * 10) - 5;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // Simplified firing logic - always fires a bullet
        return new Bullet(this.x + WIDTH / 2, this.y + HEIGHT / 2);
    }

    /**
     * Gets the x-coordinate of the tank.
     * 
     * @return The x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the tank.
     * 
     * @return The y-coordinate
     */
    public int getY() {
        return y;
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