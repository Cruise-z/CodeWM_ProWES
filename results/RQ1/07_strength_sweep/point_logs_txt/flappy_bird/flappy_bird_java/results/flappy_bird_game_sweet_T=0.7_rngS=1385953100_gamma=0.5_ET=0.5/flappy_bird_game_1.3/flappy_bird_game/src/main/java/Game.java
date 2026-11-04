/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class handles the game lifecycle, including starting the game,
 * updating game state, and checking for collisions and score updates.
 */
public class Game {
    /** The bird in the game */
    private Bird bird;
    /** The pipe in the game */
    private Pipe pipe;
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    /** Score board for managing the game score */
    private ScoreBoard scoreBoard;
    
    /**
     * Constructs a new Game instance with default entities.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = new Pipe();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
    }
    
    /**
     * Starts the game loop.
     * This method initializes the game and runs the main game loop.
     * In a real implementation, this would contain a loop that updates
     * the game state and renders the game.
     */
    public void startGame() {
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate a new pipe when the current one goes off-screen
        if (pipe.getXPosition() < -pipe.getPipeWidth()) {
            pipe.generate();
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe)) {
            // Handle collision (e.g., end game)
            System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
            return;
        }
        
        // Update score when bird passes through pipe
        // This is a simplified check - in a full implementation,
        // you'd want to track whether the bird has passed a pipe
        // and only increment once per pipe
        // For now, we'll just increment every frame for demonstration
        scoreBoard.updateScore();
    }
}