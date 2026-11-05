/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the coordination between bird, pipes, collision detection,
 * and scoring systems.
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
    
    /** The ground level for collision detection */
    private static final double GROUND_LEVEL = 400.0;
    
    /** The ceiling level for collision detection */
    private static final double CEILING_LEVEL = 0.0;
    
    /** The interval at which new pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current pipe generation counter */
    private int pipeGenerationCounter;
    
    /** The game state flag */
    private boolean isRunning;

    /**
     * Creates a new game instance with default components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.pipeGenerationCounter = 0;
        this.isRunning = true;
    }

    /**
     * Starts the main game loop.
     * This method controls the game flow and updates all game components.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(Pipe.generate());
        
        // Main game loop simulation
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
                pipes.add(Pipe.generate());
                pipeGenerationCounter = 0;
            }
            
            // Remove pipes that have moved off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.checkGroundCollision(bird, GROUND_LEVEL) ||
                collisionDetector.checkCeilingCollision(bird, CEILING_LEVEL)) {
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
            for (Pipe pipe : pipes) {
                // Simple scoring logic: increase score when bird passes a pipe
                // This assumes bird passes pipe when it goes past the pipe's x position
                if (bird.getX() > pipe.getX() + pipe.getWidth()) {
                    scoreBoard.updateScore(1);
                }
            }
            
            // Break the loop for demonstration purposes
            // In a real implementation, this would run until game over
            break;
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
     * Gets the current score board.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    /**
     * Gets whether the game is currently running.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }

    /**
     * Flap the bird.
     */
    public void flap() {
        bird.flap();
    }
}