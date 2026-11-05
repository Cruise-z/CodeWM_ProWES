/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including bird movement, pipe generation,
 * collision detection, and score updates.
 */
public class Game {
    /** The bird in the game. */
    private Bird bird;
    
    /** The list of pipes currently in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the game score. */
    private ScoreBoard scoreBoard;
    
    /** The current game state. */
    private boolean isRunning;
    
    /** The initial x-position for generating new pipes. */
    private static final double PIPE_GENERATION_X = 400.0;
    
    /** The interval between pipe generations in frames. */
    private static final int PIPE_GENERATION_INTERVAL = 150;

    /**
     * Creates a new Game instance.
     * Initializes all game components and sets the initial game state.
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
     * This method initializes the game state and begins the main game loop.
     */
    public void startGame() {
        isRunning = true;
        
        // Generate initial pipe
        pipes.add(new Pipe(PIPE_GENERATION_X));
        
        // Main game loop
        while (isRunning) {
            // Move bird
            bird.move();
            
            // Move pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getXPosition() < PIPE_GENERATION_X - PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe(PIPE_GENERATION_X));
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
            
            // Simulate frame delay (for demonstration purposes)
            try {
                Thread.sleep(16); // Approximately 60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the score for pipes that have been passed by the bird.
     * This method checks which pipes have been passed and increments the score accordingly.
     */
    private void updateScoreForPassedPipes() {
        for (Pipe pipe : pipes) {
            // Check if bird has passed this pipe (simplified check)
            if (pipe.getXPosition() + Pipe.getPipeWidth() < 0) {
                scoreBoard.updateScore();
            }
        }
    }
}