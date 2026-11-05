/**
 * Game orchestrates the main game loop and manages all game components.
 * This class handles the game lifecycle, including bird movement, pipe management,
 * collision detection, and score tracking.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** The current game state */
    private GameState currentState;
    
    /** The interval at which new pipes are generated */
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
     * Creates a new game instance with initialized components.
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
     * Starts the main game loop.
     * This method orchestrates the game flow by updating game objects
     * and checking for collisions.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(Pipe.generate());
        
        // Main game loop simulation
        while (currentState == GameState.PLAYING) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes at intervals
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(Pipe.generate());
            }
            
            // Remove pipes that have moved off-screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (checkCollisions()) {
                currentState = GameState.GAME_OVER;
                break;
            }
            
            // Update score when passing pipes
            updateScore();
            
            // For demonstration purposes, we'll simulate a delay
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
        // Check boundary collisions (ground and ceiling)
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
        // Simple scoring logic: increase score when bird passes a pipe
        // In a real implementation, you'd track which pipe was passed
        // and only increment once per pipe
        if (!pipes.isEmpty()) {
            Pipe firstPipe = pipes.get(0);
            if (firstPipe.getX() + firstPipe.getWidth() < 0) {
                scoreBoard.updateScore();
            }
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

    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
}