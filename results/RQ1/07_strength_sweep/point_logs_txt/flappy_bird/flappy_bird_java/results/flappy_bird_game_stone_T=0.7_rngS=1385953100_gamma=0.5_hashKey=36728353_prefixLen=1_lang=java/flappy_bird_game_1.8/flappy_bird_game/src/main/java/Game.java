/**
 * Game orchestrates the main game loop and manages the state of all game entities.
 * This class coordinates the bird movement, pipe generation and movement,
 * collision detection, and score updates.
 */
public class Game {
    
    /** The bird object in the game. */
    private Bird bird;
    
    /** The pipe object in the game. */
    private Pipe pipe;
    
    /** The collision detector for checking game collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score. */
    private ScoreBoard scoreBoard;
    
    /** The current game state indicating if the game is running. */
    private boolean isRunning;
    
    /** The default screen width for the game. */
    private static final int SCREEN_WIDTH = 800;
    
    /** The default screen height for the game. */
    private static final int SCREEN_HEIGHT = 500;
    
    /** The interval at which pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The counter for pipe generation timing. */
    private int pipeGenerationCounter;
    
    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipe = Pipe.generate();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.isRunning = true;
        this.pipeGenerationCounter = 0;
    }
    
    /**
     * Starts the game loop.
     * This method runs the core game logic including bird movement,
     * pipe movement, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate one iteration of the game logic
        
        // Move the bird
        bird.move();
        
        // Move the pipe
        pipe.move();
        
        // Generate new pipe periodically
        pipeGenerationCounter++;
        if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
            pipe = Pipe.generate();
            pipeGenerationCounter = 0;
        }
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipe)) {
            isRunning = false;
        }
        
        // Update score when bird passes pipe
        // For simplicity, we're assuming the bird has passed the pipe
        // In a full implementation, this would require more complex logic
        if (pipe.getXPosition() + pipe.getWidth() < 100) { // Bird x position is assumed to be 100
            scoreBoard.updateScore();
        }
    }
    
    /**
     * Gets the current state of the game.
     *
     * @return true if the game is running, false otherwise
     */
    public boolean isRunning() {
        return isRunning;
    }
    
    /**
     * Gets the current score.
     *
     * @return The current score
     */
    public int getScore() {
        return scoreBoard.getScore();
    }
    
    /**
     * Gets the bird object.
     *
     * @return The bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipe object.
     *
     * @return The pipe object
     */
    public Pipe getPipe() {
        return pipe;
    }
}