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
        this.player = new Tank(100, 100);
        this.enemies = new Tank[MAX_ENEMIES];
        this.bullets = new Bullet[MAX_BULLETS];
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
            // Generate random position for enemy tank
            int x = (int) (Math.random() * 500) + 100;
            int y = (int) (Math.random() * 500) + 100;
            enemies[i] = new Tank(x, y);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Executes one iteration of the game cycle including:
     * - Processing player input
     * - Updating game state
     * - Detecting collisions
     * - Updating scores
     */
    public void run() {
        // Game loop - simplified for demonstration purposes
        for (int i = 0; i < 100; i++) { // Simulate 100 game ticks
            // Process player actions (movement, shooting)
            processPlayerActions();

            // Update all game objects
            updateGameObjects();

            // Detect collisions
            collisionDetector.detectCollisions(bullets, enemies, player);

            // Update score based on game events
            scoreBoard.updateScore();
        }
    }

    /**
     * Processes player input actions such as movement and shooting.
     */
    private void processPlayerActions() {
        // In a real implementation, this would read from input devices
        // For simplicity, we'll simulate some actions
        player.move();
        
        // Player shoots occasionally
        if (Math.random() > 0.7) {
            Bullet bullet = player.fire();
            if (bullet != null) {
                addBullet(bullet);
            }
        }
    }

    /**
     * Updates the state of all game objects including tanks and bullets.
     */
    private void updateGameObjects() {
        // Update player tank
        player.move();

        // Update enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }

        // Update all bullets
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }

        // Remove bullets that are off-screen or have hit something
        cleanupBullets();
    }

    /**
     * Adds a new bullet to the game if there's space available.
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
     * Removes bullets that are no longer active (off-screen or hit targets).
     */
    private void cleanupBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Simple check for off-screen bullets
                if (bullets[i].getX() < 0 || bullets[i].getY() < 0 ||
                    bullets[i].getX() > 800 || bullets[i].getY() > 600) {
                    bullets[i] = null;
                }
            }
        }
    }
}