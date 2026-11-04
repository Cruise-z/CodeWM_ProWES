/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank position and properties
    private int x;
    private int y;
    private int health;
    
    // Tank movement parameters
    private static final int SPEED = 5;
    private static final int SIZE = 30;
    
    /**
     * Constructor to initialize a tank with given position and health.
     * 
     * @param x initial x-coordinate of the tank
     * @param y initial y-coordinate of the tank
     * @param health initial health of the tank
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }
    
    /**
     * Moves the tank in the current direction.
     * In a real implementation, this would be controlled by input.
     */
    public void move() {
        // Simple movement logic - moves right
        x += SPEED;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if fired, null if no bullet can be fired
     */
    public Bullet fire() {
        // Simple firing logic - creates a bullet in front of the tank
        return new Bullet(x + SIZE, y + SIZE / 2, 0); // x, y, direction
    }
    
    /**
     * Gets the current x-coordinate of the tank.
     * 
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the tank.
     * 
     * @return y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the health of the tank.
     * 
     * @return health value
     */
    public int getHealth() {
        return health;
    }
}