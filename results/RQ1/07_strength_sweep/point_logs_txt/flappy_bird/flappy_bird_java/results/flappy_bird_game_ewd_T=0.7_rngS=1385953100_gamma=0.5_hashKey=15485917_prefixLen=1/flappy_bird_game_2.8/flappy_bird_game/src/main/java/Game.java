/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird in the game. */
    private Bird bird;
    
    /** The collection of pipes in the game. */
    private Pipe[] pipes;
    
    /** The collision detector for checking bird-pipe collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The maximum number of pipes to manage simultaneously. */
    private static final int MAX_PIPES = 10;
    
    /** The distance between pipe generations. */
    private static final double PIPE_GENERATION_DISTANCE = 300.0;
    
    /** The current distance traveled by the bird. */
    private double distanceTraveled;
    
    /** Flag indicating whether the game is over. */
    private boolean isGameOver;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.distanceTraveled = 0.0;
        this.isGameOver = false;
    }

    /**
     * Starts the game loop and manages game execution.
     * This method runs the core game logic including bird movement, pipe generation,
     * pipe movement, collision detection, and score updates.
     */
    public void startGame() {
        // Initialize game state
        resetGame();
        
        // Main game loop simulation
        while (!isGameOver) {
            // Move the bird
            bird.move();
            
            // Move pipes
            movePipes();
            
            // Generate new pipes
            generatePipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                isGameOver = true;
                break;
            }
            
            // Update score
            updateScore();
            
            // Increment distance traveled
            distanceTraveled += 1.0;
        }
    }
    
    /**
     * Resets the game state to initial conditions.
     */
    private void resetGame() {
        bird = new Bird();
        pipes = new Pipe[MAX_PIPES];
        scoreBoard = new ScoreBoard();
        distanceTraveled = 0.0;
        isGameOver = false;
    }
    
    /**
     * Moves all existing pipes to the left.
     */
    private void movePipes() {
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i] != null) {
                pipes[i].move();
                // Remove pipes that have moved off screen
                if (pipes[i].isOffScreen()) {
                    pipes[i] = null;
                }
            }
        }
    }
    
    /**
     * Generates new pipes when needed.
     */
    private void generatePipes() {
        // Find the first available slot for a new pipe
        for (int i = 0; i < pipes.length; i++) {
            if (pipes[i] == null) {
                // Generate a new pipe if sufficient distance has passed
                if (distanceTraveled >= PIPE_GENERATION_DISTANCE) {
                    pipes[i] = new Pipe(800); // Start pipe at x=800
                    distanceTraveled = 0;
                }
                break;
            }
        }
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     */
    private void updateScore() {
        // In a real implementation, this would check if bird passed through a pipe
        // For simplicity, we're not implementing detailed pipe passing logic here
        // but keeping the method signature for completeness
        scoreBoard.updateScore();
    }
}