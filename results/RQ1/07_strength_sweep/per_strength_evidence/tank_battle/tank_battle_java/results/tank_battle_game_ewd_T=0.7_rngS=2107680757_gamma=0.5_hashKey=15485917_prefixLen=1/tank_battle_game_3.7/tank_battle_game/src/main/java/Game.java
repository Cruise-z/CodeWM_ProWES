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
        this.player = new Tank(100, 100);
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        
        // Initialize map
        this.map = new Map();
        
        // Initialize game systems
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize enemies
        initializeEnemies();
    }
    
    /**
     * Initializes enemy tanks at random positions.
     */
    private void initializeEnemies() {
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Generate random position within map boundaries
            int x = (int)(Math.random() * 400) + 50;
            int y = (int)(Math.random() * 400) + 50;
            enemies[i] = new Tank(x, y);
        }
    }
    
    /**
     * Main game loop that runs the game until it ends.
     * This method orchestrates the update cycle of the game.
     */
    public void run() {
        // In a real implementation, this would contain a loop
        // that continuously updates and renders the game state
        System.out.println("Game started");
        
        // Example of game flow:
        // 1. Update player tank
        player.move();
        
        // 2. Update enemies
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // 3. Update bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
        
        // 4. Detect collisions
        collisionDetector.detectCollisions(this);
        
        // 5. Update score board
        scoreBoard.updateScore();
        
        System.out.println("Game ended");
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