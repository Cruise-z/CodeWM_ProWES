/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement mechanics.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet constants
    private static final int MOVE_DISTANCE = 20;

    /**
     * Constructor for the Bullet class.
     * Initializes a bullet at the specified position.
     *
     * @param x the initial x-coordinate of the bullet
     * @param y the initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet one step forward.
     * This method updates the bullet's position.
     */
    public void move() {
        // Move the bullet forward (upwards in typical game coordinate system)
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Gets the current x-coordinate of the bullet.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y-coordinate of the bullet.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }
}