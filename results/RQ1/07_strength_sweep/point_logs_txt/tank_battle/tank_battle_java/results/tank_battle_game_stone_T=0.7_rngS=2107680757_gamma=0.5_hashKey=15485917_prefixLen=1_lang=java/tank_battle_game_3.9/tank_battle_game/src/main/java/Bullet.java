/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and properties.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private int velocityX;
    private int velocityY;
    private static final int DEFAULT_SPEED_X = 0;
    private static final int DEFAULT_SPEED_Y = -10;
    private static final int WIDTH = 5;
    private static final int HEIGHT = 10;

    /**
     * Constructor for the Bullet class.
     *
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
     * Default constructor for the Bullet class.
     * Creates a bullet with default values.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this(x, y, DEFAULT_SPEED_X, DEFAULT_SPEED_Y);
    }

    /**
     * Moves the bullet based on its velocity.
     * Updates the bullet's position according to its speed.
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
        return WIDTH;
    }

    public int getHeight() {
        return HEIGHT;
    }
}