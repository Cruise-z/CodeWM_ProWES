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
        // For now, we'll just have the player fire periodically
        if (Math.random() > 0.95) {  // 5% chance to fire each frame
            Bullet newBullet = player.fire();
            if (newBullet != null) {
                addBullet(newBullet);
            }
        }
    }
    
    /**
     * Renders the current game state.
     * In a real implementation, this would draw to a graphics context.
     */
    private void render() {
        // In a real implementation, this would render the game to screen
        // For now, we'll just print some debug info
        System.out.println("Player at: (" + player.getX() + ", " + player.getY() + ")");
        System.out.println("Enemies: " + enemies.length);
        System.out.println("Bullets: " + bullets.length);
        System.out.println("Score: " + scoreBoard.getScore());
    }
    
    /**
     * Moves all bullets in the game.
     */
    private void moveBullets() {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                bullets[i].move();
            }
        }
    }
    
    /**
     * Handles collisions between game entities.
     */
    private void handleCollisions() {
        // Detect collisions
        collisionDetector.detectCollisions(player, enemies, bullets, map);
        
        // Remove destroyed bullets
        removeDestroyedBullets();
    }
    
    /**
     * Adds a new bullet to the game.
     * @param bullet The bullet to add
     */
    private void addBullet(Bullet bullet) {
        // Create new array with one extra slot
        Bullet[] newBullets = new Bullet[bullets.length + 1];
        
        // Copy existing bullets
        System.arraycopy(bullets, 0, newBullets, 0, bullets.length);
        
        // Add new bullet
        newBullets[bullets.length] = bullet;
        
        // Replace reference
        bullets = newBullets;
    }
    
    /**
     * Removes bullets that have been marked as destroyed.
     */
    private void removeDestroyedBullets() {
        int liveBullets = 0;
        
        // Count live bullets
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                liveBullets++;
            }
        }
        
        // If no bullets were removed, return early
        if (liveBullets == bullets.length) {
            return;
        }
        
        // Create new array with only live bullets
        Bullet[] newBullets = new Bullet[liveBullets];
        int index = 0;
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                newBullets[index++] = bullet;
            }
        }
        
        // Replace reference
        bullets = newBullets;
    }
}