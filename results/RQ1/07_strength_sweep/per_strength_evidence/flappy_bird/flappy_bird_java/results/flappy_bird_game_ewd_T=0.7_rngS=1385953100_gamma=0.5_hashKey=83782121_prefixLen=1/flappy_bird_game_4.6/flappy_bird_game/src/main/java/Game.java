/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
 */
public class Game {
    /** The bird object representing the player character */
    private Bird bird;
    
    /** The list of pipes currently on screen */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game window width */
    private static final int WINDOW_WIDTH = 400;
    
    /** The game window height */
    private static final int WINDOW_HEIGHT = 400;
    
    /** The interval between pipe generations in frames */
    private static final int PIPE_GENERATION_INTERVAL = 100;
    
    /** The current frame count */
    private int frameCount;

    /**
     * Initializes a new Game instance with default game components.
     */
    public Game() {
        this.bird = new Bird(WINDOW_HEIGHT / 2);
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.frameCount = 0;
    }

    /**
     * Starts the main game loop.
     * This method controls the game flow and updates all game components.
     */
    public void startGame() {
        // Game loop - runs until collision occurs
        while (!collisionDetector.detectCollision(bird, pipes)) {
            // Update bird position
            bird.move();
            
            // Update pipe positions
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(WINDOW_WIDTH));
            }
            
            // Remove pipes that have moved off-screen
            pipes.removeIf(pipe -> pipe.isOffScreen(WINDOW_WIDTH));
            
            // Check if bird passed any pipes and update score
            updateScore();
            
            // Increment frame counter
            frameCount++;
            
            // Small delay to control game speed
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Game over - handle final state
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }

    /**
     * Updates the score when the bird passes through a pipe.
     */
    private void updateScore() {
        // For simplicity, we'll check if the bird has passed a pipe
        // In a more complex implementation, this would involve tracking which pipes have been passed
        
        // Just increment score for demonstration purposes
        // A real implementation would need to track pipe passage properly
        if (frameCount % 50 == 0 && !pipes.isEmpty()) {
            // Simple scoring logic for demo - in real game, this should be more precise
            scoreBoard.updateScore();
        }
    }
}