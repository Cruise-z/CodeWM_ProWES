/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants for tank movement
    private static final int MOVE_DISTANCE = 10;
    private static final int MAX_HEALTH = 100;
    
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
     * Moves the tank up by MOVE_DISTANCE.
     */
    public void moveUp() {
        this.y -= MOVE_DISTANCE;
    }
    
    /**
     * Moves the tank down by MOVE_DISTANCE.
     */
    public void moveDown() {
        this.y += MOVE_DISTANCE;
    }
    
    /**
     * Moves the tank left by MOVE_DISTANCE.
     */
    public void moveLeft() {
        this.x -= MOVE_DISTANCE;
    }
    
    /**
     * Moves the tank right by MOVE_DISTANCE.
     */
    public void moveRight() {
        this.x += MOVE_DISTANCE;
    }
    
    /**
     * Moves the tank in the specified direction.
     * 
     * @param direction the direction to move ('up', 'down', 'left', 'right')
     */
    public void move(String direction) {
        switch (direction.toLowerCase()) {
            case "up":
                moveUp();
                break;
            case "down":
                moveDown();
                break;
            case "left":
                moveLeft();
                break;
            case "right":
                moveRight();
                break;
            default:
                // Invalid direction, do nothing
                break;
        }
    }
    
    /**
     * Makes the tank fire a bullet.
     * 
     * @return Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // Simple implementation - create a bullet at the tank's position
        // In a real game, this might depend on tank orientation or weapon type
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return health points
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Sets the health of the tank.
     * 
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = Math.max(0, Math.min(MAX_HEALTH, health));
    }
}