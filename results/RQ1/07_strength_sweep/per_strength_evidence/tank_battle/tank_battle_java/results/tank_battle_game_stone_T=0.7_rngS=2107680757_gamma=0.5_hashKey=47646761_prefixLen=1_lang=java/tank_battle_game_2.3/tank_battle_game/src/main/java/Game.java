/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement, firing, collision detection, and scoring.
 */
public class Game {
    // Game entities
    private final Tank player;
    private final Tank[] enemies;
    private Bullet[] bullets;
    private final Map map;
    private final CollisionDetector collisionDetector;
    private final ScoreBoard scoreBoard;

    /**
     * Constructor initializes all game components.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position for player tank
        this.enemies = new Tank[]{
            new Tank(500, 100),
            new Tank(500, 500),
            new Tank(100, 500)
        };
        this.bullets = new Bullet[0]; // Start with empty bullet array
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Runs the main game loop.
     * In a real implementation, this would contain a continuous loop
     * that updates game state and renders the display.
     */
    public void run() {
        // Simulate a single game tick for demonstration purposes
        updateGameState();
    }

    /**
     * Updates the game state including movement, firing, and collision detection.
     */
    private void updateGameState() {
        // Move player tank
        player.move();

        // Move enemies
        for (Tank enemy : enemies) {
            enemy.move();
        }

        // Fire bullets (simplified logic for demo)
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            bullets = addBullet(bullets, playerBullet);
        }

        // Move all bullets
        moveAllBullets();

        // Detect collisions
        collisionDetector.detectCollisions(bullets, enemies, player, map);

        // Update score based on collisions
        scoreBoard.updateScore();
    }

    /**
     * Adds a new bullet to the bullets array.
     *
     * @param existingBullets The current array of bullets
     * @param newBullet The new bullet to add
     * @return A new array containing all bullets including the new one
     */
    private Bullet[] addBullet(Bullet[] existingBullets, Bullet newBullet) {
        Bullet[] newBullets = new Bullet[existingBullets.length + 1];
        System.arraycopy(existingBullets, 0, newBullets, 0, existingBullets.length);
        newBullets[existingBullets.length] = newBullet;
        return newBullets;
    }

    /**
     * Moves all bullets in the current bullet array.
     */
    private void moveAllBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }
}