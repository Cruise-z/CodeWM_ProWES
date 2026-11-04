/**
 * Game class orchestrates the Flappy Bird game logic.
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
    
    /** The width of the game window */
    private static final int WINDOW_WIDTH = 800;
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** The interval at which pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current pipe generation counter */
    private int pipeGenerationCounter;
    
    /** Indicates if the game is over */
    private boolean gameOver;
    
    /**
     * Constructor for Game class.
     * Initializes game components and sets up the initial state.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.pipeGenerationCounter = 0;
        this.gameOver = false;
        
        // Add the first pipe
        this.pipes.add(new Pipe(WINDOW_WIDTH));
    }
    
    /**
     * Starts the game loop.
     * This method contains the main game logic loop.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a simple game flow
        
        // Move the bird
        bird.move();
        
        // Move pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes
        pipeGenerationCounter++;
        if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
            pipes.add(new Pipe(WINDOW_WIDTH));
            pipeGenerationCounter = 0;
        }
        
        // Remove off-screen pipes
        pipes.removeIf(Pipe::isOffScreen);
        
        // Check for collisions
        if (collisionDetector.detectGroundCeilingCollision(bird)) {
            gameOver = true;
        }
        
        // Check pipe collisions
        for (Pipe pipe : pipes) {
            if (collisionDetector.detectPipeCollision(bird, pipe)) {
                gameOver = true;
                break;
            }
            
            // Update score when bird passes a pipe
            if (!pipe.isPassed() && pipe.getX() + pipe.getWidth() < bird.getX()) {
                pipe.setPassed();
                scoreBoard.updateScore();
            }
        }
    }
    
    /**
     * Makes the bird flap upward.
     * This is typically called when the player interacts with the game.
     */
    public void flap() {
        bird.flap();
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
     * Checks if the game is over.
     * 
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
    
    /**
     * Gets the bird entity.
     * 
     * @return the bird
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
}