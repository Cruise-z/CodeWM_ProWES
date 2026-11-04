/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement, firing, collision detection, and scoring.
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
    
    // Game state
    private boolean gameRunning;
    
    /**
     * Constructor for the Game class.
     * Initializes all game components and entities.
     */
    public Game() {
        // Initialize game entities
        this.player = new Tank(100, 100);  // Default position for player
        this.enemies = new Tank[3];  // Create 3 enemy tanks
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        this.bullets = new Bullet[0];  // Start with no bullets
        
        // Initialize game systems
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        
        // Initialize game state
        this.gameRunning = true;
    }
    
    /**
     * Main game loop.
     * Runs until the game is no longer running.
     */
    public void run() {
        while (gameRunning) {
            // Update game state
            update();
            
            // Process input (in a real implementation, this would come from user input)
            processInput();
            
            // Render game state (in a real implementation, this would draw to screen)
            render();
            
            // Small delay to control game speed
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including entity positions and game logic.
     */
    private void update() {
        // Move player tank
        player.move();
        
        // Move enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                enemy.move();
            }
        }
        
        // Move bullets
        moveBullets();
        
        // Handle collisions
        handleCollisions();
        
        // Update score
        scoreBoard.updateScore();
    }
    
    /**
     * Processes input from the player.
     * In a real implementation, this would read from keyboard or other input devices.
     */
    private void processInput() {
        // Example input handling - in a real game this would be more complex
        // For now, we'll just have the player tank move randomly
        player.fire(); // Fire bullet
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would draw to a graphics context.
     */
    private void render() {
        // In a real implementation, this would render the game to screen
        // For now, we'll just print some debug info
        System.out.println("Rendering game state...");
        System.out.println("Player at: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Number of bullets: " + bullets.length);
    }
    
    /**
     * Moves all bullets in the game.
     */
    private void moveBullets() {
        // Create a new array for updated bullets
        Bullet[] newBullets = new Bullet[0];
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
                
                // Only keep bullets that are still within map boundaries
                if (isWithinBounds(bullet)) {
                    // Add bullet to new array
                    Bullet[] temp = new Bullet[newBullets.length + 1];
                    System.arraycopy(newBullets, 0, temp, 0, newBullets.length);
                    temp[newBullets.length] = bullet;
                    newBullets = temp;
                }
            }
        }
        
        bullets = newBullets;
    }
    
    /**
     * Checks if a bullet is within the game map boundaries.
     * 
     * @param bullet The bullet to check
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet) {
        int x = bullet.getX();
        int y = bullet.getY();
        int width = map.getBoundaries().width;
        int height = map.getBoundaries().height;
        
        return x >= 0 && x <= width && y >= 0 && y <= height;
    }
    
    /**
     * Handles all collision detection and response.
     */
    private void handleCollisions() {
        // Detect collisions between bullets and tanks
        collisionDetector.detectCollisions(bullets, enemies, player);
        
        // Detect collisions between tanks and map boundaries
        for (Tank tank : enemies) {
            if (tank != null) {
                collisionDetector.checkBoundaryCollision(tank, map);
            }
        }
        
        collisionDetector.checkBoundaryCollision(player, map);
    }
}