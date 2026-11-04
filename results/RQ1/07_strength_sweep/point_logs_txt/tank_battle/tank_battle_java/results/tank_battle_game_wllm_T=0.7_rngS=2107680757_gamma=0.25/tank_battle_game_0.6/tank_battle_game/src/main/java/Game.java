/**
 * Game class orchestrates the main game loop and manages game entities.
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
    private static final int MAX_ENEMIES = 5;
    private static final int MAX_BULLETS = 100;

    /**
     * Constructor initializes all game components.
     * Sets up the player tank, enemy tanks, map boundaries, and game systems.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(400, 300); // Center position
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
            // Generate random position within map boundaries
            int x = (int) (Math.random() * (map.getBoundaries().width - 50) + 50);
            int y = (int) (Math.random() * (map.getBoundaries().height - 50) + 50);
            
            // Ensure enemies don't spawn too close to player
            while (Math.abs(x - player.getX()) < 100 && Math.abs(y - player.getY()) < 100) {
                x = (int) (Math.random() * (map.getBoundaries().width - 50) + 50);
                y = (int) (Math.random() * (map.getBoundaries().height - 50) + 50);
            }
            
            enemies[i] = new Tank(x, y);
        }
    }

    /**
     * Main game loop that controls the flow of the game.
     * Updates game state, handles input, detects collisions, and renders the game.
     */
    public void run() {
        // In a real implementation, this would contain a game loop
        // with input handling, update logic, and rendering
        
        // For this exercise, we'll simulate a basic game flow
        simulateGameStep();
    }

    /**
     * Simulates a single step of the game.
     * Moves entities, checks for collisions, and updates scores.
     */
    private void simulateGameStep() {
        // Move player tank (in a real game, this would respond to input)
        player.move();
        
        // Move enemy tanks (simple AI - move towards player)
        moveEnemiesTowardsPlayer();
        
        // Move bullets
        moveBullets();
        
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Update score based on collisions
        scoreBoard.updateScore();
    }

    /**
     * Moves all enemy tanks towards the player's position.
     */
    private void moveEnemiesTowardsPlayer() {
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.isAlive()) {
                // Simple AI: move towards player
                int playerX = player.getX();
                int playerY = player.getY();
                
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                
                // Calculate direction vector
                int dx = playerX - enemyX;
                int dy = playerY - enemyY;
                
                // Normalize and move
                double distance = Math.sqrt(dx * dx + dy * dy);
                if (distance > 0) {
                    dx = (int) (dx / distance * 2); // Move at speed of 2
                    dy = (int) (dy / distance * 2);
                    
                    enemy.setX(enemyX + dx);
                    enemy.setY(enemyY + dy);
                }
            }
        }
    }

    /**
     * Moves all active bullets forward.
     */
    private void moveBullets() {
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }
}