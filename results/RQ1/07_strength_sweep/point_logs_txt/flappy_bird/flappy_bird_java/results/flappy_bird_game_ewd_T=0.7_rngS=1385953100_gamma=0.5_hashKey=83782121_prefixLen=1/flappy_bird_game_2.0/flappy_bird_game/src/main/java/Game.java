/**
 * Game orchestrates the core game logic for Flappy Bird.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The current game state */
    private GameState currentState;
    
    /** The interval between pipe generations */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation */
    private int frameCount;

    /**
     * Enum representing the different states of the game.
     */
    public enum GameState {
        PLAYING,
        GAME_OVER
    }

    /**
     * Creates a new game instance with default components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.currentState = GameState.PLAYING;
        this.frameCount = 0;
    }

    /**
     * Starts the game loop.
     * This method handles the main game execution including:
     * - Bird movement
     * - Pipe movement and generation
     * - Collision detection
     * - Score updates
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(Pipe.generate());
        
        // Game loop simulation
        while (currentState == GameState.PLAYING) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(Pipe.generate());
            }
            
            // Remove pipes that have moved off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (checkCollisions()) {
                currentState = GameState.GAME_OVER;
                break;
            }
            
            // Update score when passing pipes
            updateScore();
            
            // Simulate frame delay (in a real game, this would be replaced with actual timing)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Checks for collisions between the bird and pipes or boundaries.
     *
     * @return true if a collision occurred, false otherwise
     */
    private boolean checkCollisions() {
        // Check boundary collisions
        if (collisionDetector.detectBoundaryCollision(bird)) {
            return true;
        }
        
        // Check pipe collisions
        for (Pipe pipe : pipes) {
            if (collisionDetector.detectCollision(bird, pipe)) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     */
    private void updateScore() {
        // Simple scoring logic: when bird passes through a pipe, increment score
        // In a more complex implementation, we would track which pipe was passed
        // For now, we'll just update score every time a pipe is present
        if (!pipes.isEmpty()) {
            // Just for demonstration, we're updating score here
            // In practice, this would be triggered when bird actually passes a pipe
            scoreBoard.updateScore();
        }
    }

    /**
     * Gets the current game state.
     *
     * @return the current game state
     */
    public GameState getCurrentState() {
        return currentState;
    }

    /**
     * Gets the bird object.
     *
     * @return the bird object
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
     * Gets the score board.
     *
     * @return the score board
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}