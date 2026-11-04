/**
 * Game orchestrates the Flappy Bird gameplay.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
 */
public class Game {
    /** Default game screen width */
    private static final int DEFAULT_SCREEN_WIDTH = 800;
    /** Default game screen height */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;
    
    /** The bird in the game */
    private Bird bird;
    /** The current pipe obstacle */
    private Pipe pipe;
    /** Collision detector for detecting bird-pipe collisions */
    private CollisionDetector collisionDetector;
    /** Score board for managing game score */
    private ScoreBoard scoreBoard;
    
    /** Game screen width */
    private int screenWidth;
    /** Game screen height */
    private int screenHeight;
    
    /**
     * Constructs a new Game with default screen dimensions.
     */
    public Game() {
        this(DEFAULT_SCREEN_WIDTH, DEFAULT_SCREEN_HEIGHT);
    }
    
    /**
     * Constructs a new Game with specified screen dimensions.
     * 
     * @param screenWidth the width of the game screen
     * @param screenHeight the height of the game screen
     */
    public Game(int screenWidth, int screenHeight) {
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.bird = new Bird();
        this.pipe = Pipe.generate(screenWidth, screenHeight);
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the game loop.
     * This method handles the core game logic including:
     * - Moving the bird
     * - Moving the pipe
     * - Generating new pipes
     * - Checking for collisions
     * - Updating the score
     */
    public void startGame() {
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Check if pipe is off screen and generate a new one
        if (pipe.isOffScreen(screenWidth)) {
            pipe = Pipe.generate(screenWidth, screenHeight);
        }
        
        // Check for collision between bird and pipe
        if (collisionDetector.detectCollision(bird, pipe)) {
            // In a real implementation, we would handle game over here
            System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
            return;
        }
        
        // Update score when bird passes the pipe
        // Simple logic: update score when bird passes the pipe
        // This is a basic implementation - in a full game, this would be more sophisticated
        if (bird.getXPosition() > pipe.getXPosition() + 50) {
            scoreBoard.updateScore();
        }
        
        // Print current score for demonstration
        System.out.println("Current Score: " + scoreBoard.getScore());
    }
}