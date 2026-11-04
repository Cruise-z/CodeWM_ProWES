/**
 * Game orchestrates the core game logic for Flappy Bird.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The current game state */
    private GameState gameState;
    
    /** The interval at which pipes are generated */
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
     * Creates a new game instance with default components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.gameState = GameState.PLAYING;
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
        pipes.add(Pipe.generate(400));
        
        // Game loop simulation
        while (gameState == GameState.PLAYING) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes at intervals
            frameCount++;
            if (frameCount % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(Pipe.generate(400));
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(pipe -> pipe.isOffScreen(400));
            
            // Check for collisions
            if (checkCollisions()) {
                gameState = GameState.GAME_OVER;
                break;
            }
            
            // Update score when passing pipes
            updateScore();
            
            // Simulate frame delay (in a real implementation, this would be replaced with actual timing)
            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Checks for collisions between the bird and pipes.
     * 
     * @return true if a collision occurred, false otherwise
     */
    private boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (collisionDetector.detectCollision(bird, pipe)) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (bird.getY() <= 0 || bird.getY() >= 500 - bird.getHeight()) {
            return true;
        }
        
        return false;
    }

    /**
     * Updates the score when the bird passes through a pipe.
     */
    private void updateScore() {
        // Simple scoring logic: increment score when bird passes a pipe
        // In a more complex implementation, we'd track which pipes have been passed
        // For now, we'll just update score every frame for demonstration purposes
        scoreBoard.updateScore();
    }

    /**
     * Gets the current game state.
     * 
     * @return the current game state
     */
    public GameState getGameState() {
        return gameState;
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
     * Gets the scoreboard.
     * 
     * @return the scoreboard
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }
}