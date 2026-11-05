/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement, firing, collision detection, and scoring.
 */
public class Game {
    // Game entities
    private final Tank player;
    private final Tank[] enemies;
    private Bullet[] bullets;
    private final Map map;
    private final CollisionDetector collisionDetector;
    private final ScoreBoard scoreBoard;

    /**
     * Constructor initializes all game components with default values.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Player starts at position (100, 100)
        this.enemies = new Tank[]{
            new Tank(500, 500),
            new Tank(300, 200)
        };
        this.bullets = new Bullet[0];  // Start with no bullets
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Runs the main game loop.
     * In a real implementation, this would include input handling,
     * updating game state, rendering, and frame rate control.
     */
    public void run() {
        // Simulate a simple game cycle
        // Move player tank
        player.move();
        
        // Fire bullets from player
        Bullet bullet = player.fire();
        if (bullet != null) {
            addBullet(bullet);
        }
        
        // Move all bullets
        moveBullets();
        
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
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        newBullets[bullets.length] = bullet;
        bullets = newBullets;
    }

    /**
     * Moves all bullets in the game.
     */
    private void moveBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }

    // Getters for game entities (used by collision detector and score board)
    
    /**
     * Gets the player tank.
     * 
     * @return The player tank
     */
    public Tank getPlayer() {
        return player;
    }

    /**
     * Gets all enemy tanks.
     * 
     * @return Array of enemy tanks
     */
    public Tank[] getEnemies() {
        return enemies;
    }

    /**
     * Gets all bullets in the game.
     * 
     * @return Array of bullets
     */
    public Bullet[] getBullets() {
        return bullets;
    }

    /**
     * Gets the game map.
     * 
     * @return The game map
     */
    public Map getMap() {
        return map;
    }

    /**
     * Gets the collision detector.
     * 
     * @return The collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Gets the score board.
     * 
     * @return The score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}