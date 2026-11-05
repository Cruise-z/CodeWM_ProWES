/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    /** The x coordinate of the tank */
    private int x;
    
    /** The y coordinate of the tank */
    private int y;
    
    /** The health of the tank */
    private int health;

    /**
     * Constructor for the Tank class.
     *
     * @param x the initial x coordinate of the tank
     * @param y the initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }

    /**
     * Moves the tank by a fixed amount in the current direction.
     * In a real implementation, this would handle movement logic based on input.
     */
    public void move() {
        // For simplicity, we're just incrementing the x coordinate
        // In a real game, this would be more complex
        this.x += 5;
    }

    /**
     * Fires a bullet from the tank.
     * Returns null if the tank cannot fire (e.g., out of ammo).
     *
     * @return a new Bullet object if fired, otherwise null
     */
    public Bullet fire() {
        // For simplicity, we're creating a bullet at the tank's position
        // In a real game, this would depend on tank orientation and ammo count
        return new Bullet(this.x, this.y);
    }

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
     * Gets the health of the tank.
     *
     * @return the health value
     */
    public int getHealth() {
        return health;
    }
}