/**
 * Game class orchestrates the main game loop and manages game state.
 * This class coordinates all game entities and systems.
 */
public class Game {
    // Game entities and systems
    private Tank player;
    private Tank[] enemies;
    private Bullet[] bullets;
    private Map map;
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    /**
     * Default constructor initializes game components.
     */
    public Game() {
        // Initialize game components
        this.map = new Map();
        this.player = new Tank(100, 100); // Start player at position (100, 100)
        this.enemies = new Tank[3]; // Initialize 3 enemy tanks
        this.enemies[0] = new Tank(200, 200);
        this.enemies[1] = new Tank(300, 300);
        this.enemies[2] = new Tank(400, 400);
        this.bullets = new Bullet[0]; // Initially no bullets
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop that runs the game.
     * Continuously updates game state and renders the game.
     */
    public void run() {
        // Game loop
        while (true) {
            // Update player tank
            player.move();

            // Update enemy tanks
            for (Tank enemy : enemies) {
                enemy.move();
            }

            // Update bullets
            updateBullets();

            // Detect collisions
            collisionDetector.detectCollisions(this);

            // Update score
            scoreBoard.updateScore(this);

            // Add a small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the position of all bullets in the game.
     */
    private void updateBullets() {
        // Move all bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }

        // Remove bullets that have gone off-screen or hit something
        // This is a simplified implementation
        // In a real game, you'd want to properly manage bullet lifecycle
    }

    // Getters for game components (needed for collision detection and scoring)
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

    /**
     * Adds a bullet to the game.
     * @param bullet the bullet to add
     */
    public void addBullet(Bullet bullet) {
        // Create a new array with increased size
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        
        // Add new bullet
        newBullets[bullets.length] = bullet;
        
        // Replace the old array
        bullets = newBullets;
    }
}