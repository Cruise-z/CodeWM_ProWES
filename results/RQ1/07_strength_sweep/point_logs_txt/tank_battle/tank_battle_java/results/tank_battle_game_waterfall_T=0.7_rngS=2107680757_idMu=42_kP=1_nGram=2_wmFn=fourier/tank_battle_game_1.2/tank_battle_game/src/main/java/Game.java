/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score updates throughout the game lifecycle.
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
    private static final int MAX_BULLETS = 100;
    private static final int MAX_ENEMIES = 10;

    /**
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map, collision detector, and score board.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100, 10); // x, y, health
        this.enemies = new Tank[MAX_ENEMIES];
        for (int i = 0; i < MAX_ENEMIES; i++) {
            this.enemies[i] = new Tank(200 + i * 50, 200, 10);
        }
        this.bullets = new Bullet[MAX_BULLETS];
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Main game loop that controls the flow of the game.
     * Continuously updates game state until the game ends.
     */
    public void run() {
        // Game loop
        while (!isGameOver()) {
            updateGameState();
            render();
            try {
                Thread.sleep(100); // Control game speed
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        displayFinalScore();
    }

    /**
     * Updates the state of all game entities.
     * Handles movement, shooting, and collision detection.
     */
    private void updateGameState() {
        // Move player tank
        player.move();

        // Move enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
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
        collisionDetector.detectCollisions(player, enemies, bullets, map);

        // Update score based on collisions
        scoreBoard.updateScore();
    }

    /**
     * Renders the current game state.
     * In a real implementation, this would draw graphics to the screen.
     */
    private void render() {
        // In a real implementation, this method would handle rendering
        // For now, we'll just print some debug information
        System.out.println("Rendering game state...");
        System.out.println("Player position: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Enemies alive: " + countAliveEnemies());
        System.out.println("Bullets fired: " + countFiredBullets());
    }

    /**
     * Checks if the game is over.
     * 
     * @return true if the game should end, false otherwise
     */
    private boolean isGameOver() {
        // Game ends when player is dead or all enemies are destroyed
        return player.getHealth() <= 0 || countAliveEnemies() == 0;
    }

    /**
     * Displays the final score at the end of the game.
     */
    private void displayFinalScore() {
        System.out.println("Game Over!");
        System.out.println("Final Score: " + scoreBoard.getScore());
    }

    /**
     * Counts how many enemies are still alive.
     * 
     * @return number of alive enemies
     */
    private int countAliveEnemies() {
        int count = 0;
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                count++;
            }
        }
        return count;
    }

    /**
     * Counts how many bullets have been fired.
     * 
     * @return number of fired bullets
     */
    private int countFiredBullets() {
        int count = 0;
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                count++;
            }
        }
        return count;
    }
}