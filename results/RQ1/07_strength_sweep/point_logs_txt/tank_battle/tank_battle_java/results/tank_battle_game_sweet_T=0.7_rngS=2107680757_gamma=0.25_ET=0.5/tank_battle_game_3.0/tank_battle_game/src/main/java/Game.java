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
     * Constructor for the Game class.
     * Initializes all game components including player tank, enemy tanks,
     * map boundaries, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);
        this.enemies = new Tank[MAX_ENEMIES];
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200);
        }
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop.
     * This method controls the flow of the game by updating positions,
     * checking collisions, and managing scores.
     */
    public void run() {
        // Game loop simulation
        for (int i = 0; i < 10; i++) { // Simulate 10 game steps
            // Move player tank
            player.move();
            
            // Move enemy tanks
            for (Tank enemy : enemies) {
                enemy.move();
            }
            
            // Fire bullets (simplified for demo)
            Bullet bullet = player.fire();
            if (bullet != null) {
                bullets[0] = bullet;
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