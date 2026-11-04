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
     * Main game loop that runs the game.
     * Continuously updates game state until the game ends.
     */
    public void run() {
        // Game loop
        while (!isGameOver()) {
            // Update game state
            updateGameState();
            
            // Process input (in a real implementation, this would handle user input)
            processInput();
            
            // Render game (in a real implementation, this would draw the game)
            render();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Display final score
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }

    /**
     * Updates the state of all game entities.
     * Moves tanks, bullets, and checks for collisions.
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
        collisionDetector.detectCollisions(this);
        
        // Update score
        scoreBoard.updateScore();
    }

    /**
     * Processes user input.
     * In a real implementation, this would handle keyboard/controller input.
     */
    private void processInput() {
        // In a real implementation, this would check for user input
        // and respond accordingly (e.g., move tank, fire bullet)
    }

    /**
     * Renders the current game state.
     * In a real implementation, this would draw the game to the screen.
     */
    private void render() {
        // In a real implementation, this would render the game elements
        // to the display
    }

    /**
     * Checks if the game is over.
     * 
     * @return true if the game should end, false otherwise
     */
    private boolean isGameOver() {
        // Game ends when player's health reaches zero or all enemies are destroyed
        return player.getHealth() <= 0 || areAllEnemiesDestroyed();
    }

    /**
     * Checks if all enemy tanks have been destroyed.
     * 
     * @return true if all enemies are destroyed, false otherwise
     */
    private boolean areAllEnemiesDestroyed() {
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                return false;
            }
        }
        return true;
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

    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}