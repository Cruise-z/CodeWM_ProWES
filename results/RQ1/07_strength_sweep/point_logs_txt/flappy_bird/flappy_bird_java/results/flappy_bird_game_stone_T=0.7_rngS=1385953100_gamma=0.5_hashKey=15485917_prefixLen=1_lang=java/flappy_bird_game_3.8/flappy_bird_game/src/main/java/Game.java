/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is running */
    private boolean isRunning;
    
    /** The initial x position for new pipes */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The interval at which new pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;

    /**
     * Constructs a new Game object and initializes its components.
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
     * This method initializes the game state and begins the game execution.
     */
    public void startGame() {
        isRunning = true;
        int pipeGenerationCounter = 0;
        
        // In a real implementation, this would be replaced with a proper game loop
        // For this exercise, we'll simulate a simple game cycle
        while (isRunning) {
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
            
            // Remove off-screen pipes
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.checkGroundCollision(bird) || 
                collisionDetector.checkCeilingCollision(bird)) {
                isRunning = false;
                break;
            }
            
            // Check pipe collisions
            for (Pipe pipe : pipes) {
                if (collisionDetector.checkPipeCollision(bird, pipe)) {
                    isRunning = false;
                    break;
                }
            }
            
            // Update score when passing pipes
            // Note: This is a simplified implementation
            // In a full game, this would need more sophisticated logic
            for (Pipe pipe : pipes) {
                // Simple check: if bird passed a pipe (this is a simplification)
                // In a real game, we'd track which pipes have been passed
            }
            
            // Break the loop for demonstration purposes
            // In a real game, this would run continuously until game over
            break;
        }
    }

    /**
     * Makes the bird flap upward.
     * This method is typically called when the player triggers the jump action.
     */
    public void flap() {
        bird.flap();
    }

    /**
     * Gets the current score of the game.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }

    /**
     * Gets the bird entity.
     *
     * @return the bird entity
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
     * Gets the collision detector.
     *
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Gets the score board.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}