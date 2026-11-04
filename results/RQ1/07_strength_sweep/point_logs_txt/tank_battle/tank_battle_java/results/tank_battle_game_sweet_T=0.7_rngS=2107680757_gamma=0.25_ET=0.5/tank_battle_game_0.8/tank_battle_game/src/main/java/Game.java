/**
 * Game class orchestrates the game lifecycle and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score updates throughout the game loop.
 */
public class Game {
    // Game entities
    private Tank player;
    private Tank[] enemies;
    private Bullet[] bullets;
    private Map map;
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;

    // Game constants
    private static final int MAX_ENEMIES = 5;
    private static final int MAX_BULLETS = 100;

    /**
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map boundaries, and game systems.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemy tanks
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200 + i * 30);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Updates all game entities and handles game state transitions.
     */
    public void run() {
        // Game loop
        while (true) {
            // Move player tank
            player.move();
            
            // Move enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null) {
                    enemy.move();
                }
            }
            
            // Move bullets
            for (Bullet bullet : bullets) {
                if (bullet != null) {
                    bullet.move();
                }
            }
            
            // Detect collisions
            collisionDetector.detectCollisions(this);
            
            // Update score
            scoreBoard.updateScore();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    // Getters for game entities (used by collision detector and score board)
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