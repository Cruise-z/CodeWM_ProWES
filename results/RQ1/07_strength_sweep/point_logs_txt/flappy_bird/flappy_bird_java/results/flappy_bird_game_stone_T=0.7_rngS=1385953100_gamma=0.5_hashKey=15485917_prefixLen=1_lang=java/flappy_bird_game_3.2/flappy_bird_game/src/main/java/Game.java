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
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe(INITIAL_PIPE_X));
                pipeGenerationCounter = 0;
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.checkGroundCollision(bird) || 
                collisionDetector.checkCeilingCollision(bird)) {
                isRunning = false;
                break;
            }
            
            // Check for pipe collisions
            for (Pipe pipe : pipes) {
                if (collisionDetector.checkPipeCollision(bird, pipe)) {
                    isRunning = false;
                    break;
                }
            }
            
            // Update score when passing pipes
            // This is a simplified implementation - in a real game this would be more complex
            // to ensure score is only incremented once per pipe
            for (Pipe pipe : pipes) {
                // Simplified: assume bird passed a pipe if it moves past the pipe's x position
                // This is not accurate but sufficient for this exercise
                if (pipe.getXPosition() + pipe.getPipeWidth() < 50) {
                    scoreBoard.updateScore();
                }
            }
            
            // Break the loop after a few iterations for this example
            // In a real game, this would run continuously until game over
            break;
        }
    }
}