/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the game state, bird movement, pipe generation,
 * collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking player's score */
    private ScoreBoard scoreBoard;
    
    /** The game running state */
    private boolean isRunning;
    
    /** The game window width */
    private static final int WINDOW_WIDTH = 800;
    
    /** The game window height */
    private static final int WINDOW_HEIGHT = 600;

    /**
     * Constructor for the Game class.
     * Initializes all game components.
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
     * Initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        
        // Initialize the first pipe
        pipes.add(new Pipe());
        
        // Main game loop
        while (isRunning) {
            // Move the bird
            bird.move();
            
            // Move pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WINDOW_WIDTH - 300) {
                pipes.add(new Pipe());
            }
            
            // Remove off-screen pipes
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isRunning = false;
                break;
            }
            
            // Update score for passed pipes
            updateScoreForPassedPipes();
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the score for pipes that have been successfully passed.
     */
    private void updateScoreForPassedPipes() {
        // Check if the bird has passed any pipes
        for (Pipe pipe : pipes) {
            // If the bird has passed this pipe (bird's x coordinate is greater than pipe's x coordinate + pipe width)
            if (bird.getX() > pipe.getX() + pipe.getWidth()) {
                scoreBoard.updateScore();
                break; // Only increment score once per pipe
            }
        }
    }
}