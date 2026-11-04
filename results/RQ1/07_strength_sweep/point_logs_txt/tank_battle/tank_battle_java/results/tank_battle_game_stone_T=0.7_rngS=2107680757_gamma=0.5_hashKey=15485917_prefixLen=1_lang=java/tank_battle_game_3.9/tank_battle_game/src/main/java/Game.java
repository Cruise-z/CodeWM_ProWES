/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including initialization, updating game state,
 * detecting collisions, and managing the score board.
 */
public class Game {
    // Game entities
    private Tank player;
    private Tank[] enemies;
    private Bullet[] bullets;
    private Map map;
    
    // Game systems
    private CollisionDetector collisionDetector;
    private ScoreBoard scoreBoard;
    
    // Game constants
    private static final int MAX_ENEMIES = 5;
    private static final int MAX_BULLETS = 100;
    
    /**
     * Constructor for the Game class.
     * Initializes all game components and entities.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 50);  // Example initial position and health
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize enemies
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200, 30);  // Example positions
        }
    }
    
    /**
     * Main game loop.
     * This method runs the core game loop which updates the game state,
     * processes user input, detects collisions, and renders the game.
     */
    public void run() {
        // In a real implementation, this would contain a loop that continues
        // until the game ends. For this simplified version, we'll just perform
        // one cycle of game updates.
        
        // Move player tank
        player.move();
        
        // Move enemies
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Fire bullets (simplified - in reality this would depend on user input)
        Bullet playerBullet = player.fire();
        if (playerBullet != null) {
            addBullet(playerBullet);
        }
        
        // Move bullets
        moveBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score board
        scoreBoard.updateScore();
    }
    
    /**
     * Adds a bullet to the bullets array.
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
     * Moves all active bullets.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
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