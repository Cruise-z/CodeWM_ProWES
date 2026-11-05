/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank position
    private int x;
    private int y;
    
    // Tank health
    private int health;
    
    // Constants
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor initializes a tank with default position.
     */
    public Tank() {
        this(0, 0);
    }

    /**
     * Constructor initializes a tank with specified position.
     * 
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Tank(int x, int y) {
        this(x, y, DEFAULT_HEALTH);
    }

    /**
     * Constructor initializes a tank with specified position and health.
     * 
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     * @param health the initial health value
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank up by the move distance.
     */
    public void moveUp() {
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Moves the tank down by the move distance.
     */
    public void moveDown() {
        this.y += MOVE_DISTANCE;
    }

    /**
     * Moves the tank left by the move distance.
     */
    public void moveLeft() {
        this.x -= MOVE_DISTANCE;
    }

    /**
     * Moves the tank right by the move distance.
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
                // Do nothing for invalid directions
                break;
        }
    }

    /**
     * Moves the tank by updating its position.
     * This method can be extended to include boundary checking or other movement logic.
     */
    public void move() {
        // Default implementation does nothing
        // Movement logic can be implemented here or through directional methods
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // Simple implementation - creates a bullet at the tank's current position
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Sets the x coordinate of the tank.
     * 
     * @param x the new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the y coordinate of the tank.
     * 
     * @param y the new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Gets the current health of the tank.
     * 
     * @return the health value
     */
    public int getHealth() {
        return health;
    }

    /**
     * Sets the health of the tank.
     * 
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}