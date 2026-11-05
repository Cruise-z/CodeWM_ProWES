/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
 */
public class Game {
    /** The bird object in the game */
    private Bird bird;
    /** The pipe object in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions between bird and pipes */
    private CollisionDetector collisionDetector;
    /** Score board for tracking and updating the player's score */
    private ScoreBoard scoreBoard;

    /**
     * Constructor for Game class.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }

    /**
     * Starts the game loop.
     * This method contains the main game logic and runs until a collision occurs.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a basic game flow
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one is off screen
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe)) {
            // Handle collision (e.g., end game)
            System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
            return;
        }
        
        // Update score if bird passes through pipe
        // Note: This is a simplified check - in a full implementation,
        // we'd need to track whether the bird has passed a pipe
        // For now, we'll assume it's always possible to pass a pipe
        scoreBoard.updateScore();
        
        // Print current game state
        System.out.println("Bird Position: (" + bird.getXPosition() + ", " + bird.getYPosition() + ")");
        System.out.println("Pipe Position: " + pipe.getXPosition());
        System.out.println("Score: " + scoreBoard.getScore());
    }
}