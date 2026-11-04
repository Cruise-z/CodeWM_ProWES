/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants for tank movement
    private static final int MOVE_SPEED = 5;
    private static final int TANK_WIDTH = 40;
    private static final int TANK_HEIGHT = 40;
    
    /**
     * Constructor for Tank class.
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank in the current direction.
     * This is a placeholder implementation - in a real game this would include
     * direction handling and boundary checking.
     */
    public void move() {
        // Simple movement logic - moves right
        this.x += MOVE_SPEED;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object fired from the tank
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x + TANK_WIDTH, this.y + TANK_HEIGHT / 2);
    }
    
    /**
     * Gets the current x-coordinate of the tank.
     * 
     * @return x-coordinate of the tank
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the tank.
     * 
     * @return y-coordinate of the tank
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the health of the tank.
     * 
     * @return health value of the tank
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Reduces the tank's health when hit.
     * 
     * @param damage Damage amount to be applied
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }
    
    /**
     * Checks if the tank is still alive.
     * 
     * @return true if tank has health greater than 0, false otherwise
     */
    public boolean isAlive() {
        return this.health > 0;
    }
}