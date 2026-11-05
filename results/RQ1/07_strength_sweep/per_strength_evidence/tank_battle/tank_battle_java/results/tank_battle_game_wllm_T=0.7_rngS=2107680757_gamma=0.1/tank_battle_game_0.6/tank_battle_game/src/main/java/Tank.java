/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor initializes a tank with default position.
     */
    public Tank() {
        this(0, 0);
    }

    /**
     * Constructor initializes a tank at specified position.
     *
     * @param x X coordinate of tank's position
     * @param y Y coordinate of tank's position
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Moves the tank up by MOVE_DISTANCE units.
     */
    public void moveUp() {
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Moves the tank down by MOVE_DISTANCE units.
     */
    public void moveDown() {
        this.y += MOVE_DISTANCE;
    }

    /**
     * Moves the tank left by MOVE_DISTANCE units.
     */
    public void moveLeft() {
        this.x -= MOVE_DISTANCE;
    }

    /**
     * Moves the tank right by MOVE_DISTANCE units.
     */
    public void moveRight() {
        this.x += MOVE_DISTANCE;
    }

    /**
     * Moves the tank in the specified direction.
     * 
     * @param direction Direction to move ('up', 'down', 'left', 'right')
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
     * @return Bullet object fired by the tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current X coordinate of the tank.
     *
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current Y coordinate of the tank.
     *
     * @return Y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the health of the tank.
     *
     * @return Health value
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Sets the health of the tank.
     *
     * @param health New health value
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Moves the tank in a random direction.
     * This method is used for enemy tank movement.
     */
    public void moveRandomly() {
        // Simple random movement implementation
        int direction = (int) (Math.random() * 4);
        switch (direction) {
            case 0:
                moveUp();
                break;
            case 1:
                moveDown();
                break;
            case 2:
                moveLeft();
                break;
            case 3:
                moveRight();
                break;
        }
    }
}