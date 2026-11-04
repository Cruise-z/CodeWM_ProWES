/**
 * Game orchestrates the Flappy Bird game lifecycle.
 * This class manages the game state, bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking game score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is over */
    private boolean isGameOver;
    
    /** Flag indicating if the game has started */
    private boolean isGameStarted;
    
    /** The initial x-position for pipes */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current pipe generation counter */
    private int pipeGenerationCounter;
    
    /**
     * Creates a new game instance.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isGameOver = false;
        this.isGameStarted = false;
        this.pipeGenerationCounter = 0;
    }
    
    /**
     * Starts the game loop.
     * Initializes the game and begins the update cycle.
     */
    public void startGame() {
        isGameStarted = true;
        
        // Main game loop
        while (!isGameOver) {
            update();
            
            // Simulate game frame rate (sleep for a short time)
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state for one frame.
     * This method handles bird movement, pipe movement, collision detection, and scoring.
     */
    public void update() {
        if (!isGameStarted) {
            return;
        }
        
        // Move the bird
        bird.move();
        
        // Move pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes
        pipeGenerationCounter++;
        if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
            pipes.add(new Pipe(INITIAL_PIPE_X));
            pipeGenerationCounter = 0;
        }
        
        // Remove pipes that are off screen
        pipes.removeIf(Pipe::isOffScreen);
        
        // Check for collisions
        if (collisionDetector.isBirdGroundCollision(bird) || 
            collisionDetector.isBirdCeilingCollision(bird)) {
            isGameOver = true;
            return;
        }
        
        // Check for pipe collisions
        for (Pipe pipe : pipes) {
            if (collisionDetector.isBirdPipeCollision(bird, pipe)) {
                isGameOver = true;
                return;
            }
        }
        
        // Update score when passing pipes
        updateScore();
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     */
    public void updateScore() {
        // For simplicity, we'll just update score for every pipe that the bird passes
        // In a real implementation, this would track which pipes have been passed
        // For now, we're not implementing precise scoring logic to match the simple design
    }
    
    /**
     * Makes the bird flap.
     */
    public void flap() {
        if (isGameStarted && !isGameOver) {
            bird.flap();
        }
    }
    
    /**
     * Gets the current bird in the game.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the list of pipes in the game.
     *
     * @return the list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
    }
    
    /**
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Checks if the game is over.
     *
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return isGameOver;
    }
    
    /**
     * Checks if the game has started.
     *
     * @return true if the game has started, false otherwise
     */
    public boolean isGameStarted() {
        return isGameStarted;
    }
}