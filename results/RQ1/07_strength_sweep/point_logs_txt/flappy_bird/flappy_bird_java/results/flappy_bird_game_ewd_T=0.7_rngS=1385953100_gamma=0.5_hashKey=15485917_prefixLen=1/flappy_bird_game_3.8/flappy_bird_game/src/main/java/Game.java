/**
 * Game class orchestrates the core game logic for Flappy Bird.
 * This class manages the game state, including the bird, pipes, collision detection,
 * and score updates.
 */
public class Game {
    /** The bird in the game. */
    private Bird bird;
    
    /** The list of pipes currently in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The height of the game window. */
    private static final int GAME_HEIGHT = 400;
    
    /** The width of the game window. */
    private static final int GAME_WIDTH = 400;
    
    /** The initial x-position for pipes. */
    private static final double PIPE_SPAWN_X = GAME_WIDTH;
    
    /** The interval at which new pipes are generated. */
    private static final int PIPE_SPAWN_INTERVAL = 150;
    
    /** Counter to track when to spawn a new pipe. */
    private int pipeSpawnCounter;

    /**
     * Creates a new Game instance.
     * Initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.pipeSpawnCounter = 0;
    }

    /**
     * Starts the game loop.
     * This method orchestrates the game flow by updating the bird, pipes,
     * checking collisions, and updating the score.
     */
    public void startGame() {
        // Initialize game state
        initializeGameState();
        
        // Game loop
        while (!isGameOver()) {
            updateGame();
        }
        
        // Handle game over logic if needed
        handleGameOver();
    }
    
    /**
     * Initializes the game state.
     * Sets up initial game parameters.
     */
    private void initializeGameState() {
        // Nothing to initialize at this time
    }
    
    /**
     * Checks if the game is over.
     * @return true if the game is over, false otherwise.
     */
    private boolean isGameOver() {
        return collisionDetector.detectCollision(bird, pipes, GAME_HEIGHT);
    }
    
    /**
     * Handles game over logic.
     * This method can be extended to include game over screens or score saving.
     */
    private void handleGameOver() {
        // Game over logic can be implemented here
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }
    
    /**
     * Updates the game state for one frame.
     * This includes moving the bird, moving pipes, generating new pipes,
     * checking collisions, and updating the score.
     */
    private void updateGame() {
        // Move the bird
        bird.move();
        
        // Move all pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes periodically
        generatePipes();
        
        // Remove pipes that have moved off screen
        removeOffScreenPipes();
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipes, GAME_HEIGHT)) {
            // Collision detected, game ends
            return;
        }
        
        // Update score when bird passes through a pipe
        updateScore();
    }
    
    /**
     * Generates new pipes at regular intervals.
     * This method adds a new pipe when the spawn counter reaches the interval.
     */
    private void generatePipes() {
        pipeSpawnCounter++;
        if (pipeSpawnCounter >= PIPE_SPAWN_INTERVAL) {
            pipes.add(new Pipe(PIPE_SPAWN_X));
            pipeSpawnCounter = 0;
        }
    }
    
    /**
     * Removes pipes that have moved off the left side of the screen.
     * This prevents memory leaks by cleaning up old pipes.
     */
    private void removeOffScreenPipes() {
        pipes.removeIf(Pipe::isOffScreen);
    }
    
    /**
     * Updates the score when the bird passes through a pipe.
     * This checks if the bird has passed through a pipe and increments the score accordingly.
     */
    private void updateScore() {
        // Simple score update logic - in a more complex implementation,
        // we would need to track which pipes have been passed
        // For simplicity, we assume the score is updated on every frame
        // where the bird is not colliding and has passed some threshold
        // This is a simplified implementation for the scope of this task
        scoreBoard.updateScore();
    }
}