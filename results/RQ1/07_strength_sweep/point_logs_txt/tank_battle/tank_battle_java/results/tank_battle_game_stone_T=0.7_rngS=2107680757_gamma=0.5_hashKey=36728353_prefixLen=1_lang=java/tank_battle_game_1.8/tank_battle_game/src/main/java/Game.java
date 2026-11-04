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
        
        // Initialize map and game systems
        this.map = new Map();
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
            // Simple initialization - in real game this would be more sophisticated
            this.enemies[i] = new Tank(200 + i * 50, 200 + i * 30);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * This method runs until the game is over.
     */
    public void run() {
        // Game loop
        while (!isGameOver()) {
            // Update game state
            updateGameState();
            
            // Render game (in a real implementation, this would handle graphics)
            render();
            
            // Small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Game over - display final score
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }

    /**
     * Updates the state of all game entities.
     * This includes moving tanks, bullets, and checking for collisions.
     */
    private void updateGameState() {
        // Move player tank
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Move bullets
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
        
        // Detect collisions
        checkCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }

    /**
     * Checks for collisions between game entities.
     */
    private void checkCollisions() {
        // Check player bullet collisions
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null && bullets[i].isPlayerBullet()) {
                collisionDetector.detectCollisions(bullets[i], enemies, map);
            }
        }
        
        // Check enemy bullet collisions
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null && !bullets[i].isPlayerBullet()) {
                collisionDetector.detectCollisions(bullets[i], new Tank[]{player}, map);
            }
        }
    }

    /**
     * Renders the current state of the game.
     * In a real implementation, this would handle graphics rendering.
     */
    private void render() {
        // In a real game, this would draw the current state
        // For now, we just print a simple status
        System.out.println("Rendering game state...");
        System.out.println("Player position: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Enemies alive: " + countAliveEnemies());
        System.out.println("Score: " + scoreBoard.getScore());
    }

    /**
     * Determines if the game is over.
     * 
     * @return true if the game is over, false otherwise
     */
    private boolean isGameOver() {
        // Game ends when player is destroyed or all enemies are destroyed
        return player.isDestroyed() || countAliveEnemies() == 0;
    }

    /**
     * Counts the number of alive enemies.
     * 
     * @return the number of alive enemies
     */
    private int countAliveEnemies() {
        int count = 0;
        for (Tank enemy : enemies) {
            if (enemy != null && !enemy.isDestroyed()) {
                count++;
            }
        }
        return count;
    }
}