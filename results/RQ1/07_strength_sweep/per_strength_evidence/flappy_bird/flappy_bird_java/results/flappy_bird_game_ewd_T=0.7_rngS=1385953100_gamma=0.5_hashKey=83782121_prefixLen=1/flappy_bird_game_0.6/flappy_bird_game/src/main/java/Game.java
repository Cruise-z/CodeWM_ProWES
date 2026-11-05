/**
 * Game orchestrates the main game loop and manages all game components.
 * This class coordinates the bird, pipes, collision detection, and scoring.
 */
public class Game {
    
    /** The bird object representing the player character */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the game score */
    private ScoreBoard scoreBoard;
    
    /** The current game state */
    private GameState currentState;
    
    /** The interval between pipe generations */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current frame count for pipe generation */
    private int frameCount;
    
    /**
     * Enum representing the possible game states.
     */
    public enum GameState {
        PLAYING,
        GAME_OVER
    }
    
    /**
     * Creates a new game instance.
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
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(400));
        
        // Main game loop
        while (currentState == GameState.PLAYING) {
            update();
            // In a real implementation, we would add rendering here
            try {
                Thread.sleep(20); // ~50 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Updates the game state including bird movement, pipe movement,
     * collision detection, and score updates.
     */
    private void update() {
        // Move the bird
        bird.move();
        
        // Move all pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes
        frameCount++;
        if (frameCount >= PIPE_GENERATION_INTERVAL) {
            pipes.add(new Pipe(400));
            frameCount = 0;
        }
        
        // Remove off-screen pipes
        pipes.removeIf(Pipe::isOffScreen);
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipes.get(0))) {
            currentState = GameState.GAME_OVER;
            return;
        }
        
        // Update score
        for (Pipe pipe : pipes) {
            scoreBoard.updateScore(pipe);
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
     * Gets the current score.
     *
     * @return the current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Makes the bird flap upward.
     */
    public void flap() {
        bird.flap();
    }
}