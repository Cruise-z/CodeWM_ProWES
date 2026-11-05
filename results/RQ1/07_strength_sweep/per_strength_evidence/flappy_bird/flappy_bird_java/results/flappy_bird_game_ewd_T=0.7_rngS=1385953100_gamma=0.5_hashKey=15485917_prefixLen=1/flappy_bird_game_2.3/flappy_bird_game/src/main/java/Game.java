/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird object in the game. */
    private Bird bird;
    
    /** The array of pipes in the game. */
    private Pipe[] pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the game score. */
    private ScoreBoard scoreBoard;
    
    /** The maximum number of pipes to manage. */
    private static final int MAX_PIPES = 10;
    
    /** The distance between pipe generations. */
    private static final double PIPE_GENERATION_DISTANCE = 300.0;
    
    /** The current x position for generating the next pipe. */
    private double nextPipeXPosition;
    
    /** Flag indicating if the game is over. */
    private boolean gameOver;

    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.nextPipeXPosition = 400.0;
        this.gameOver = false;
    }

    /**
     * Starts the game loop and manages the game lifecycle.
     * This method runs the core game logic including bird movement, pipe generation,
     * pipe movement, collision detection, and score updates.
     */
    public void startGame() {
        // Initialize game state
        resetGame();
        
        // Game loop
        while (!gameOver) {
            // Move the bird
            bird.move();
            
            // Generate new pipes as needed
            generatePipes();
            
            // Move existing pipes
            movePipes();
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                gameOver = true;
                break;
            }
            
            // Update score when passing pipes
            updateScore();
        }
        
        // Game over logic can be added here if needed
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }
    
    /**
     * Resets the game to its initial state.
     */
    private void resetGame() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.scoreBoard = new ScoreBoard();
        this.nextPipeXPosition = 400.0;
        this.gameOver = false;
    }
    
    /**
     * Generates new pipes when necessary.
     */
    private void generatePipes() {
        // Check if we need to generate a new pipe
        if (nextPipeXPosition <= 0) {
            // Find the first available slot in the pipes array
            for (int i = 0; i < MAX_PIPES; i++) {
                if (pipes[i] == null) {
                    pipes[i] = new Pipe(800); // Start pipes at x=800
                    nextPipeXPosition = 800 + PIPE_GENERATION_DISTANCE;
                    break;
                }
            }
        }
    }
    
    /**
     * Moves all existing pipes to the left.
     */
    private void movePipes() {
        for (int i = 0; i < MAX_PIPES; i++) {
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
     * Updates the score when the bird passes through a pipe.
     */
    private void updateScore() {
        // Simple scoring logic: give points when bird passes through a pipe
        // In a more complex implementation, we would track which pipes have been passed
        // For simplicity, we'll just increment the score every frame when bird is moving
        // This is a basic placeholder - real implementation would need more sophisticated tracking
        scoreBoard.updateScore();
    }
}