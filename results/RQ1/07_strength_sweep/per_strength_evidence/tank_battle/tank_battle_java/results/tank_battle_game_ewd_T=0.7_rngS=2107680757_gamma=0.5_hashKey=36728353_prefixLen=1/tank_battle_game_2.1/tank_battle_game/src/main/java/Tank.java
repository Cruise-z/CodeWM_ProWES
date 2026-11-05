/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    /** The health of the tank */
    private int health;
    
    /** The x coordinate of the tank */
    private int x;
    
    /** The y coordinate of the tank */
    private int y;
    
    /** The width of the tank */
    private static final int WIDTH = 50;
    
    /** The height of the tank */
    private static final int HEIGHT = 50;

    /**
     * Constructor for the Tank class.
     *
     * @param x the initial x coordinate of the tank
     * @param y the initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.health = 100;
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the tank by a fixed amount in the current direction.
     * For simplicity, this implementation moves the tank right and down.
     */
    public void move() {
        // Move tank right and down
        this.x += 5;
        this.y += 5;
    }

    /**
     * Fires a bullet from the tank.
     * The bullet is fired in the direction the tank is facing (right).
     *
     * @return the bullet that was fired, or null if no bullet could be fired
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x + WIDTH, this.y + HEIGHT / 2);
    }

    /**
     * Gets the health of the tank.
     *
     * @return the health of the tank
     */
    public int getHealth() {
        return health;
    }

    /**
     * Gets the x coordinate of the tank.
     *
     * @return the x coordinate of the tank
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the tank.
     *
     * @return the y coordinate of the tank
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the width of the tank.
     *
     * @return the width of the tank
     */
    public static int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the tank.
     *
     * @return the height of the tank
     */
    public static int getHeight() {
        return HEIGHT;
    }
}