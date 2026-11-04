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
     * Default constructor for Game.
     * Initializes all game components with default values.
     */
    public Game() {
        // Initialize game components
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize player tank
        this.player = new Tank(100, 100);
        
        // Initialize enemy tanks
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        
        // Initialize bullets array
        this.bullets = new Bullet[0];
    }

    /**
     * Runs the main game loop.
     * This method controls the flow of the game by updating game state,
     * handling input, detecting collisions, and rendering the game.
     */
    public void run() {
        // In a real implementation, this would contain the main game loop
        // For now, we'll simulate basic operations
        
        // Move player tank
        player.move();
        
        // Player fires a bullet
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            // Add bullet to bullets array
            Bullet[] newBullets = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
            newBullets[bullets.length] = playerBullet;
            bullets = newBullets;
        }
        
        // Move all bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score
        scoreBoard.updateScore();
    }

    // Getters for game components (needed for testing and access)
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