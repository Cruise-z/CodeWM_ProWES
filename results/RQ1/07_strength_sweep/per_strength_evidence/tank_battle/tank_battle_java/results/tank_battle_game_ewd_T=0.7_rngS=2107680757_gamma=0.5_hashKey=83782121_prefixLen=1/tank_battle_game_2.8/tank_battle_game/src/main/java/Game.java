/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score tracking throughout the game lifecycle.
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
     * Constructor initializes all game components and sets up the initial game state.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Starting position for player
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemies with default positions
        for (int i = 0; i < MAX_ENEMIES; i++) {
            enemies[i] = new Tank(200 + i * 50, 200);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Executes the sequence: move entities, fire bullets, detect collisions,
     * update scores, and render (if needed).
     */
    public void run() {
        // Game loop - for demonstration purposes, we'll simulate a few iterations
        for (int i = 0; i < 10; i++) {
            // Move player tank
            player.move();
            
            // Fire bullets from player
            Bullet bullet = player.fire();
            if (bullet != null) {
                // Add bullet to active bullets array
                addBullet(bullet);
            }
            
            // Move all enemies
            for (Tank enemy : enemies) {
                enemy.move();
                
                // Enemies fire randomly
                if (Math.random() > 0.7) { // 30% chance to fire
                    Bullet enemyBullet = enemy.fire();
                    if (enemyBullet != null) {
                        addBullet(enemyBullet);
                    }
                }
            }
            
            // Move all active bullets
            moveAllBullets();
            
            // Detect collisions
            collisionDetector.detectCollisions(this);
            
            // Update score based on game events
            scoreBoard.updateScore();
        }
    }

    /**
     * Adds a bullet to the active bullets array.
     *
     * @param bullet The bullet to add
     */
    private void addBullet(Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == null) {
                bullets[i] = bullet;
                break;
            }
        }
    }

    /**
     * Moves all active bullets in the game.
     */
    private void moveAllBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }

    // Getters for game entities (used by collision detector)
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

    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}