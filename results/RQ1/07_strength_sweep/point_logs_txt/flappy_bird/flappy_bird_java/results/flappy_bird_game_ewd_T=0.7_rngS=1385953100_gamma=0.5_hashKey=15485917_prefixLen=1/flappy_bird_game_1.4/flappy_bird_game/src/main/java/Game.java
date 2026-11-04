/**
 * Game orchestrates the Flappy Bird game logic.
 * This class manages the game state and coordinates between different game components.
 */
public class Game {
    
    /** The bird in the game. */
    private Bird bird;
    
    /** The pipes in the game. */
    private Pipe[] pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the game score. */
    private ScoreBoard scoreBoard;
    
    /** The maximum number of pipes to manage. */
    private static final int MAX_PIPES = 10;
    
    /** The initial x-position for pipes. */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The gap between pipe generations. */
    private static final double PIPE_GENERATION_GAP = 200.0;
    
    /** The current x-position for generating the next pipe. */
    private double nextPipeX;
    
    /** Indicates if the game is over. */
    private boolean gameOver;
    
    /**
     * Creates a new Game instance and initializes game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new Pipe[MAX_PIPES];
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.nextPipeX = INITIAL_PIPE_X;
        this.gameOver = false;
        
        // Initialize the first pipe
        this.pipes[0] = new Pipe(nextPipeX);
        this.nextPipeX += PIPE_GENERATION_GAP;
    }
    
    /**
     * Starts the game loop.
     * This method orchestrates the game flow including bird movement,
     * pipe movement and generation, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would be a loop with timing control
        // For this exercise, we'll simulate a single frame update
        
        if (gameOver) {
            return;
        }
        
        // Move the bird
        bird.move();
        
        // Move pipes
        for (Pipe pipe : pipes) {
            if (pipe != null) {
                pipe.move();
            }
        }
        
        // Generate new pipes as needed
        generateNewPipes();
        
        // Check for collisions
        if (collisionDetector.detectCollision(bird, pipes)) {
            gameOver = true;
        }
        
        // Update score
        scoreBoard.updateScore(pipes, 0); // Bird is always at x=0 in this simplified model
    }
    
    /**
     * Generates new pipes when necessary.
     */
    private void generateNewPipes() {
        // Check if we need to generate a new pipe
        if (pipes[pipes.length - 1] == null || 
            pipes[pipes.length - 1].getXPosition() < nextPipeX - PIPE_GENERATION_GAP) {
            
            // Find the first null slot to place the new pipe
            for (int i = 0; i < pipes.length; i++) {
                if (pipes[i] == null) {
                    pipes[i] = new Pipe(nextPipeX);
                    nextPipeX += PIPE_GENERATION_GAP;
                    break;
                }
            }
        }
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
     * Gets the bird in the game.
     * 
     * @return the bird object
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the pipes in the game.
     * 
     * @return the array of pipes
     */
    public Pipe[] getPipes() {
        return pipes;
    }
    
    /**
     * Checks if the game is over.
     * 
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
}