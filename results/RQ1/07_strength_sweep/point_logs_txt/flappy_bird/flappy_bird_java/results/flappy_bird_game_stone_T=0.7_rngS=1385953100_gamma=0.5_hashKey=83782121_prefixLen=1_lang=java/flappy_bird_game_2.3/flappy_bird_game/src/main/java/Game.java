/**
 * Game orchestrates the core game logic for Flappy Bird.
 * This class manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game. */
    private Bird bird;
    
    /** The list of pipes in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The current game state indicating if the game is running. */
    private boolean isRunning;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = false;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the main game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipes.add(new Pipe(400));
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getXPosition() < 200) {
                pipes.add(new Pipe(400));
            }
            
            // Remove off-screen pipes
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score
            // For simplicity, we assume the score increases when a pipe is passed
            // In a real implementation, this would be more complex
            if (!pipes.isEmpty()) {
                Pipe firstPipe = pipes.get(0);
                if (firstPipe.getXPosition() + Pipe.getPIPE_WIDTH() < 50) {
                    scoreBoard.updateScore();
                }
            }
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}