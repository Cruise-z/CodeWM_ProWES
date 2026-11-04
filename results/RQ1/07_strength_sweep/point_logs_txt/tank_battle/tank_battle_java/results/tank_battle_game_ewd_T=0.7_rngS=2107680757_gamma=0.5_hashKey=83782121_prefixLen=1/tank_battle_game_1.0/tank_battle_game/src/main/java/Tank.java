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
        this.x = 0;
        this.y = 0;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Constructor initializes a tank at specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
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
                // Do nothing for invalid direction
                break;
        }
    }

    /**
     * Fires a bullet from the tank's current position.
     *
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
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
     * @return health value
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
        this.health = health;
    }

    /**
     * Moves the tank to a new position.
     *
     * @param x new x coordinate
     * @param y new y coordinate
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
}