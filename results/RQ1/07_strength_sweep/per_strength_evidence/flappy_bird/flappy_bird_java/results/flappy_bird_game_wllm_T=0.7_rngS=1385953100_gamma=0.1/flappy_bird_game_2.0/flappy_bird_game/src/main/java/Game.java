/**
 * Game class orchestrates the Flappy Bird game logic.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    /** The pipe entity in the game */
    private Pipe pipe;
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /**
     * Constructor for Game class.
     * Initializes all game components with default values.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the Flappy Bird game.
     * This method runs the main game loop and handles game state transitions.
     */
    public void startGame() {
        // In a real implementation, this would contain the game loop
        // For now, we'll just demonstrate the basic orchestration
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one is off-screen
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe)) {
            // Handle collision (e.g., end game)
            System.out.println("Game Over! Collision detected.");
            return;
        }
        
        // Update score (example condition - bird passes through pipe)
        // In a real implementation, this would be more sophisticated
        if (bird.getXPosition() > pipe.getXPosition() + pipe.getWidth()) {
            scoreBoard.updateScore();
        }
        
        // Print current game state (for demonstration purposes)
        System.out.println("Bird position: (" + bird.getXPosition() + ", " + bird.getYPosition() + ")");
        System.out.println("Pipe position: (" + pipe.getXPosition() + ", " + pipe.getTopPipeHeight() + ")");
        System.out.println("Score: " + scoreBoard.getScore());
    }
}