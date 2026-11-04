/**
 * Game class orchestrates the main game loop and manages all game entities.
 * This class coordinates the movement of tanks, bullets, collision detection,
 * and score updates throughout the game lifecycle.
 */
public class Game {
    /** Player tank controlled by the user */
    private Tank player;
    
    /** Array of enemy tanks */
    private Tank[] enemies;
    
    /** Array of active bullets in the game */
    private Bullet[] bullets;
    
    /** Game map defining boundaries and constraints */
    private Map map;
    
    /** Collision detector for handling entity interactions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking game progress */
    private ScoreBoard scoreBoard;
    
    /** Default constructor initializes all game components */
    public Game() {
        this.player = new Tank(100, 100);  // Initialize player at position (100, 100)
        this.enemies = new Tank[3];        // Initialize 3 enemy tanks
        this.bullets = new Bullet[0];      // Start with no bullets
        
        // Initialize enemies at different positions
        for (int i = 0; i < enemies.length; i++) {
            enemies[i] = new Tank(200 + i * 100, 200);
        }
        
        this.map = new Map();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Main game loop that runs continuously until the game ends.
     * Controls the flow of the game by updating all entities and checking for collisions.
     */
    public void run() {
        // In a real implementation, this would contain a loop that continues
        // until game over condition is met
        update();
        detectCollisions();
        updateScore();
    }
    
    /**
     * Updates the state of all game entities including tanks and bullets.
     * Moves tanks and bullets according to their behavior logic.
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
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                bullet.move();
            }
        }
    }
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and updates the game state accordingly.
     */
    private void detectCollisions() {
        collisionDetector.detectCollisions(player, enemies, bullets, map);
    }
    
    /**
     * Updates the game score based on events like hits or kills.
     * Invokes the score board to update points.
     */
    private void updateScore() {
        scoreBoard.updateScore();
    }
}