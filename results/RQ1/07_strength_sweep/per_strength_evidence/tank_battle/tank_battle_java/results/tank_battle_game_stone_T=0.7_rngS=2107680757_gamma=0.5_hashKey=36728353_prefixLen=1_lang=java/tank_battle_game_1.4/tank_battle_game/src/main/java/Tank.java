/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Default tank size
    private static final int TANK_WIDTH = 40;
    private static final int TANK_HEIGHT = 40;

    /**
     * Constructor to initialize a tank with given position.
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
     * Move the tank to a new position.
     * In a real implementation, this would include movement logic
     * and boundary checking.
     */
    public void move() {
        // Simple movement logic - in a real game this would be more complex
        // For now just incrementing position
        this.x += 5;
        this.y += 5;
    }

    /**
     * Fire a bullet from the tank.
     * Returns a new bullet object that can be added to the game world.
     *
     * @return Bullet fired from this tank
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(this.x + TANK_WIDTH / 2, this.y + TANK_HEIGHT / 2);
    }

    /**
     * Get the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Get the health of the tank.
     *
     * @return tank health
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Set the health of the tank.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}