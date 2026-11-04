/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private int speed;
    
    // Bullet constants
    private static final int DEFAULT_SPEED = 10;

    /**
     * Constructor for the Bullet class.
     * 
     * @param x initial x position
     * @param y initial y position
     * @param speed speed of the bullet
     */
    public Bullet(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        this.speed = speed;
    }

    /**
     * Moves the bullet according to its speed.
     * The bullet moves vertically (up or down) based on its speed.
     */
    public void move() {
        this.y += this.speed;
    }

    /**
     * Gets the current x position of the bullet.
     * 
     * @return x position
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y position of the bullet.
     * 
     * @return y position
     */
    public int getY() {
        return y;
    }
}