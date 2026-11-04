/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement within the game world.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Default values
    private static final int MOVE_DISTANCE = 5;

    /**
     * Constructor initializes a bullet at the specified position.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet up by the defined move distance.
     */
    public void move() {
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Gets the current x coordinate of the bullet.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
}