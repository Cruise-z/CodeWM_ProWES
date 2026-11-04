/**
 * Game orchestrator that manages the core game lifecycle.
 * Coordinates between bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking game score */
    private ScoreBoard scoreBoard;
    
    /** The game window width */
    private static final int WINDOW_WIDTH = 400;
    
    /** The game window height */
    private static final int WINDOW_HEIGHT = 400;
    
    /** The interval at which pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current pipe generation counter */
    private int pipeGenerationCounter;
    
    /** Flag indicating if the game is over */
    private boolean gameOver;

    /**
     * Creates a new game instance with default settings.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.pipeGenerationCounter = 0;
        this.gameOver = false;
    }

    /**
     * Starts the game loop and manages game state.
     * Continues until the game is over.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(WINDOW_WIDTH));
        
        // Main game loop simulation
        while (!gameOver) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe(WINDOW_WIDTH));
                pipeGenerationCounter = 0;
            }
            
            // Remove pipes that have moved off-screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                gameOver = true;
                break;
            }
            
            // Update score when passing pipes
            updateScore();
            
            // For demonstration purposes, we simulate a small delay
            try {
                Thread.sleep(50); // Sleep for 50ms to simulate game loop timing
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the score when the bird passes through pipes.
     * This method assumes that pipes are passed from left to right.
     */
    private void updateScore() {
        // Find the first pipe that the bird has passed
        for (Pipe pipe : pipes) {
            // If the bird has passed this pipe and it hasn't been counted yet
            if (bird.getX() > pipe.getX() + pipe.getWidth()) {
                scoreBoard.updateScore();
                break;
            }
        }
    }

    /**
     * Gets the current bird object.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }

    /**
     * Gets the list of pipes.
     *
     * @return the list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }

    /**
     * Gets the current score board.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    /**
     * Gets the game over status.
     *
     * @return true if game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
}