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
        initializeEnemies();
    }

    /**
     * Initializes enemy tanks at random positions.
     */
    private void initializeEnemies() {
        for (int i = 0; i < MAX_ENEMIES; i++) {
            // Generate random position for each enemy
            int x = (int)(Math.random() * 500) + 200; // Random x between 200 and 700
            int y = (int)(Math.random() * 300) + 50;  // Random y between 50 and 350
            
            enemies[i] = new Tank(x, y);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Updates game state and handles user input.
     */
    public void run() {
        // Game loop continues until interrupted
        while (!Thread.currentThread().isInterrupted()) {
            try {
                // Update game state
                updateGameState();
                
                // Process user input (in a real game, this would come from input handlers)
                processInput();
                
                // Render game state (in a real game, this would involve graphics rendering)
                render();
                
                // Control game speed
                Thread.sleep(100); // 100ms delay between updates
            } catch (InterruptedException e) {
                // Restore interrupt status and exit loop
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates all game entities and handles game logic.
     */
    private void updateGameState() {
        // Move player tank
        player.move();
        
        // Move all enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Move all bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
        
        // Detect collisions
        collisionDetector.detectCollisions(this);
        
        // Update score based on game events
        scoreBoard.updateScore();
    }

    /**
     * Processes user input for controlling the game.
     * In this simplified version, it just demonstrates the concept.
     */
    private void processInput() {
        // In a full implementation, this would check for keyboard/controller input
        // For now, we simulate some actions
        if (Math.random() > 0.9) { // 10% chance to fire
            Bullet bullet = player.fire();
            if (bullet != null) {
                // Add bullet to active bullets array
                for (int i = 0; i < bullets.length; i++) {
                    if (bullets[i] == null) {
                        bullets[i] = bullet;
                        break;
                    }
                }
            }
        }
    }

    /**
     * Renders the current game state.
     * In a real game, this would involve drawing graphics to screen.
     */
    private void render() {
        // In a real game, this would contain rendering logic
        // For now, it's just a placeholder showing where rendering would happen
        System.out.println("Rendering game state...");
    }

    // Getter methods for testing purposes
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