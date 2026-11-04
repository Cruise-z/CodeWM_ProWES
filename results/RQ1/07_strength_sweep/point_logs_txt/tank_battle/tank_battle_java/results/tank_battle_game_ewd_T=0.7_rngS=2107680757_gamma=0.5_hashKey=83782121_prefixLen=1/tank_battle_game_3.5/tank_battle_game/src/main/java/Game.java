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
        this.map = new Map();
        this.player = new Tank(100, 100); // Start player at position (100, 100)
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();

        // Initialize enemies
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Place enemies randomly within map boundaries
            int x = (int)(Math.random() * (map.getBoundaries().width - 50));
            int y = (int)(Math.random() * (map.getBoundaries().height - 50));
            enemies[i] = new Tank(x, y);
        }
    }

    /**
     * Main game loop that runs the simulation.
     * Continuously updates game state and handles user input.
     */
    public void run() {
        // Game loop continues until interrupted
        while (!Thread.currentThread().isInterrupted()) {
            try {
                // Update game state
                updateGameState();
                
                // Render game (in a real implementation, this would involve graphics)
                render();
                
                // Control game speed
                Thread.sleep(100); // 10 FPS
                
            } catch (InterruptedException e) {
                // Restore interrupt status and exit
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates all game entities and handles game logic.
     * This method manages tank movements, bullet updates, and collision detection.
     */
    private void updateGameState() {
        // Move player tank
        player.move();
        
        // Move enemies (simple AI: move towards player)
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                enemy.moveTowards(player.getX(), player.getY());
            }
        }
        
        // Update all bullets
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
        
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Update score based on game events
        scoreBoard.updateScore();
    }

    /**
     * Renders the current game state.
     * In a full implementation, this would handle graphics rendering.
     */
    private void render() {
        // Placeholder for rendering logic
        // In a real game, this would draw tanks, bullets, and other game elements
    }
}