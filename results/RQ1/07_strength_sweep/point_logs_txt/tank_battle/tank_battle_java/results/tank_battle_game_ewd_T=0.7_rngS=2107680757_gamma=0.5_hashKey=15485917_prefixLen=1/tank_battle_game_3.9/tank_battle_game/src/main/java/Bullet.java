/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement and properties.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private int velocityX;
    private int velocityY;
    private static final int BULLET_WIDTH = 5;
    private static final int BULLET_HEIGHT = 5;

    /**
     * Constructor for the Bullet class.
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param velocityX horizontal velocity
     * @param velocityY vertical velocity
     */
    public Bullet(int x, int y, int velocityX, int velocityY) {
        this.x = x;
        this.y = y;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
    }

    /**
     * Moves the bullet based on its velocity.
     * Updates the bullet's position according to its speed and direction.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }

    // Getters for bullet properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getVelocityX() {
        return velocityX;
    }

    public int getVelocityY() {
        return velocityY;
    }

    public int getWidth() {
        return BULLET_WIDTH;
    }

    public int getHeight() {
        return BULLET_HEIGHT;
    }
}