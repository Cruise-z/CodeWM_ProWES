/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including initialization, updating game state,
 * checking for collisions, and managing the score.
 */
public class Game {
    /** The bird object representing the player character */
    private Bird bird;
    
    /** The list of pipes currently on screen */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game object interactions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The current game state */
    private GameState currentState;
    
    /** The height of the game screen */
    private static final double SCREEN_HEIGHT = 500.0;
    
    /** The width of the game screen */
    private static final double SCREEN_WIDTH = 500.0;
    
    /** The interval at which new pipes are generated */
    private static final double PIPE_GENERATION_INTERVAL = 150.0;
    
    /** The x-coordinate where pipes start appearing */
    private static final double PIPE_SPAWN_X = SCREEN_WIDTH;
    
    /** The time since last pipe was generated */
    private double timeSinceLastPipe;
    
    /**
     * Enum representing the different states of the game.
     */
    public enum GameState {
        RUNNING,
        GAME_OVER
    }

    /**
     * Initializes a new game instance with default settings.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.currentState = GameState.RUNNING;
        this.timeSinceLastPipe = 0.0;
    }

    /**
     * Starts the main game loop.
     * This method controls the game flow and updates all game components.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(Pipe.generate(PIPE_SPAWN_X));
        
        // Main game loop simulation
        while (currentState == GameState.RUNNING) {
            // Update bird position
            bird.move();
            
            // Update all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            timeSinceLastPipe += 1.0; // Simplified delta time
            if (timeSinceLastPipe >= PIPE_GENERATION_INTERVAL) {
                pipes.add(Pipe.generate(PIPE_SPAWN_X));
                timeSinceLastPipe = 0.0;
            }
            
            // Remove pipes that have moved off-screen
            pipes.removeIf(pipe -> pipe.isOffScreen(SCREEN_WIDTH));
            
            // Check for collisions
            if (checkCollisions()) {
                currentState = GameState.GAME_OVER;
                break;
            }
            
            // Update score when passing pipes
            updateScore();
            
            // For demo purposes, we simulate a delay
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
        if (collisionDetector.detectBoundaryCollision(bird, SCREEN_HEIGHT)) {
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
        // For simplicity, assume the first pipe is the one just passed
        if (!pipes.isEmpty()) {
            Pipe firstPipe = pipes.get(0);
            // If bird has passed the pipe (simple check)
            if (firstPipe.getX() + firstPipe.getWidth() < 50) { // Bird's fixed x position
                scoreBoard.updateScore();
            }
        }
    }
}