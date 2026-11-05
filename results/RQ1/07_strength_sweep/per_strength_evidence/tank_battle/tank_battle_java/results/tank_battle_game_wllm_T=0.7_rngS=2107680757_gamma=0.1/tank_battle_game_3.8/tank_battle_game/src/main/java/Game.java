/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score updates throughout the game.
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
     * bullets array, map, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100); // Default position for player
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize enemy tanks
        initializeEnemies();
    }

    /**
     * Initializes enemy tanks at random positions.
     */
    private void initializeEnemies() {
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Simple initialization - in a real game these would be placed strategically
            this.enemies[i] = new Tank(200 + i * 50, 200 + i * 30);
        }
    }

    /**
     * Main game loop that runs the game.
     * This method controls the flow of the game by updating game state,
     * handling input, rendering (if applicable), and checking win/lose conditions.
     */
    public void run() {
        // In a real implementation, this would contain a loop with:
        // 1. Input processing
        // 2. Update game state
        // 3. Render game
        // 4. Check game end conditions
        
        // For this implementation, we'll simulate a basic game flow
        System.out.println("Starting game...");
        
        // Simulate player moving and firing
        player.move();
        Bullet bullet = player.fire();
        if (bullet != null) {
            addBullet(bullet);
        }
        
        // Simulate enemy movement and firing
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
                Bullet enemyBullet = enemy.fire();
                if (enemyBullet != null) {
                    addBullet(enemyBullet);
                }
            }
        }
        
        // Update bullets
        updateBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score
        scoreBoard.updateScore();
        
        System.out.println("Game round completed.");
    }

    /**
     * Adds a bullet to the bullets array.
     * 
     * @param bullet the bullet to add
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
     * Updates the position of all active bullets.
     */
    private void updateBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }

    // Getters for game entities (used by collision detector and other components)
    
    /**
     * Gets the player tank.
     * 
     * @return the player tank
     */
    public Tank getPlayer() {
        return player;
    }

    /**
     * Gets the array of enemy tanks.
     * 
     * @return the array of enemy tanks
     */
    public Tank[] getEnemies() {
        return enemies;
    }

    /**
     * Gets the array of bullets.
     * 
     * @return the array of bullets
     */
    public Bullet[] getBullets() {
        return bullets;
    }

    /**
     * Gets the game map.
     * 
     * @return the game map
     */
    public Map getMap() {
        return map;
    }

    /**
     * Gets the collision detector.
     * 
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Gets the score board.
     * 
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}