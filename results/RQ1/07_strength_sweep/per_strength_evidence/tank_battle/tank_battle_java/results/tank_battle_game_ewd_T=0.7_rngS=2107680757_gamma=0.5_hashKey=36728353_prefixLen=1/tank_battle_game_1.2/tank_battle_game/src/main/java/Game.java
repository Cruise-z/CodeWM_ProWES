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
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemies
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200);
        }
    }

    /**
     * Main game loop that runs the game.
     * This method controls the flow of the game by updating positions,
     * checking collisions, and managing the score.
     */
    public void run() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a simple game flow
        
        // Move player tank
        player.move();
        
        // Move enemies
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Fire bullets (simplified logic)
        Bullet bullet = player.fire();
        if (bullet != null) {
            // Add bullet to array (simplified)
            for (int i = 0; i < bullets.length; i++) {
                if (bullets[i] == null) {
                    bullets[i] = bullet;
                    break;
                }
            }
        }
        
        // Move bullets
        for (Bullet b : bullets) {
            if (b != null) {
                b.move();
            }
        }
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score
        scoreBoard.updateScore();
    }

    // Getters for game entities (used by collision detector and other components)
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