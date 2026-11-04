/**
 * Game class orchestrates the main game loop and manages game state.
 * This class coordinates all game entities and systems.
 */
public class Game {
    // Game entities and systems
    private final Tank player;
    private final Tank[] enemies;
    private Bullet[] bullets;
    private final Map map;
    private final CollisionDetector collisionDetector;
    private final ScoreBoard scoreBoard;

    /**
     * Default constructor for the Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 50); // Example initial position and health
        this.enemies = new Tank[3]; // Initialize array for enemies
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200, 50); // Example positions
        }
        this.bullets = new Bullet[0]; // Start with empty bullet array
        this.map = new Map(); // Initialize map with default boundaries
        this.collisionDetector = new CollisionDetector(); // Initialize collision detector
        this.scoreBoard = new ScoreBoard(); // Initialize score board
    }

    /**
     * Main game loop method.
     * This method controls the flow of the game by updating game state,
     * handling user input, and rendering the game.
     */
    public void run() {
        // Game loop - simplified for demonstration
        // In a real implementation, this would run continuously until game over
        
        // Move player tank
        player.move();
        
        // Player fires bullet
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // Move all bullets
        moveAllBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score
        scoreBoard.updateScore();
    }

    /**
     * Adds a bullet to the game's bullet array.
     *
     * @param bullet The bullet to add
     */
    private void addBullet(Bullet bullet) {
        // Create new array with one additional slot
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        // Add new bullet
        newBullets[bullets.length] = bullet;
        // Replace reference
        bullets = newBullets;
    }

    /**
     * Moves all bullets in the game.
     */
    private void moveAllBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }

    // Getter methods for game entities
    public Tank getPlayer() {
        return player;
    }

    public Tank[] getEnemies() {
        return enemies;
    }

    public Bullet[] getBullets() {
        return bullets;
    }

    public Map getMap() {
        return map;
    }

    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}