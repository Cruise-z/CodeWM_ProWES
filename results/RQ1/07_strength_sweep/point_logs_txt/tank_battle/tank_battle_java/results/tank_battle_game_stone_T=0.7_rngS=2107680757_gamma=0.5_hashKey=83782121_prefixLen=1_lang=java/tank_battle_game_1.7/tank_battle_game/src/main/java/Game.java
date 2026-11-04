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
        this.player = new Tank(100, 100); // Default position
        this.enemies = new Tank[3];
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0]; // Empty array initially
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop that runs the simulation.
     * This method controls the flow of the game by updating game state,
     * checking for collisions, and updating scores.
     */
    public void run() {
        // In a real implementation, this would contain a loop with timing control
        // For now, we'll simulate a single tick
        
        // Move player tank
        player.move();
        
        // Fire bullets from player
        Bullet newBullet = player.fire();
        if (newBullet != null) {
            // Add new bullet to bullets array
            Bullet[] newBullets = new Bullet[bullets.length + 1];
            System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
            newBullets[bullets.length] = newBullet;
            bullets = newBullets;
        }
        
        // Move all bullets
        for (int i = 0; i < bullets.length; i++) {
            bullets[i].move();
        }
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score based on game events
        scoreBoard.updateScore();
    }

    // Getters for game components (used by collision detector and other systems)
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