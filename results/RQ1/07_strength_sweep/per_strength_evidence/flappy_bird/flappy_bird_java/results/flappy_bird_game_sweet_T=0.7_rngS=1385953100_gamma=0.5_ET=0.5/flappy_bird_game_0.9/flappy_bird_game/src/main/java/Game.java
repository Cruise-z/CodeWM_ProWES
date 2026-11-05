/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    /** The pipe obstacle in the game */
    private Pipe pipe;
    /** Collision detector for detecting collisions */
    private CollisionDetector collisionDetector;
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /**
     * Constructs a new Game instance with default game entities.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game state and runs the main game loop.
     */
    public void startGame() {
        // In a real implementation, this would contain the game loop
        // For now, we'll just demonstrate the orchestration
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe if the current one is off screen
        if (pipe.isOffScreen()) {
            pipe.generate();
        }
        
        // Check for collisions
        boolean collision = collisionDetector.detectCollision(bird, pipe);
        
        // Update score if bird passes through pipe
        // Note: This is a simplified check - in a real game, you'd want to track
        // whether the bird has passed a pipe once
        if (!collision) {
            // Simple condition to simulate passing a pipe
            // In a real implementation, this would be more sophisticated
            if (bird.getXPosition() > pipe.getXPosition() + pipe.getTopPipeHeight()) {
                scoreBoard.updateScore();
            }
        }
        
        // Handle collision (game over scenario)
        if (collision) {
            System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
        } else {
            System.out.println("Score: " + scoreBoard.getScore());
        }
    }
}