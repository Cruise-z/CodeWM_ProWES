/**
 * Game orchestrates the Flappy Bird game logic.
 * This class manages the game lifecycle, including bird movement,
 * pipe generation and movement, collision detection, and score updates.
 */
public class Game {
    
    /** The bird in the game. */
    private Bird bird;
    
    /** The list of pipes in the game. */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions. */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for managing the game score. */
    private ScoreBoard scoreBoard;
    
    /** The width of the game window. */
    private static final int GAME_WIDTH = 400;
    
    /** The height of the game window. */
    private static final int GAME_HEIGHT = 400;
    
    /** The interval at which pipes are generated. */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The current distance traveled by the game. */
    private int distanceTraveled;
    
    /** Indicates whether the game is over. */
    private boolean gameOver;
    
    /**
     * Creates a new Game instance.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.distanceTraveled = 0;
        this.gameOver = false;
    }
    
    /**
     * Starts the game loop.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(GAME_WIDTH));
        
        // Main game loop simulation
        while (!gameOver) {
            // Move the bird
            bird.move();
            
            // Move pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes
            distanceTraveled++;
            if (distanceTraveled % PIPE_GENERATION_INTERVAL == 0) {
                pipes.add(new Pipe(GAME_WIDTH));
            }
            
            // Remove off-screen pipes
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (checkCollisions()) {
                gameOver = true;
                break;
            }
            
            // Update score
            updateScore();
            
            // Simulate frame delay (in a real game this would be replaced by actual timing)
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
    
    /**
     * Checks for collisions between the bird and pipes or ground/ceiling.
     *
     * @return true if a collision occurred, false otherwise
     */
    private boolean checkCollisions() {
        // Check collision with ground or ceiling
        if (collisionDetector.detectGroundOrCeilingCollision(bird)) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            if (collisionDetector.detectPipeCollision(bird, pipe)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Updates the score when the bird passes a pipe.
     */
    private void updateScore() {
        for (Pipe pipe : pipes) {
            if (!pipe.isPassed() && pipe.getXPosition() + pipe.getWidth() < 50) {
                pipe.markAsPassed();
                scoreBoard.updateScore();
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
     * Makes the bird flap.
     */
    public void flap() {
        bird.flap();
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
     * Checks if the game is over.
     *
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
}