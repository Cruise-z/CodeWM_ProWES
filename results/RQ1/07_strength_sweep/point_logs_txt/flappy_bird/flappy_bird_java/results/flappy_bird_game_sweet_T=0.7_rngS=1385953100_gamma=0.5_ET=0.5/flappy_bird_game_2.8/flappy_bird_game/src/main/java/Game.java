/**
 * Game orchestrates the main game loop and manages all game entities.
 * This class coordinates the bird movement, pipe generation and movement,
 * collision detection, and score updates.
 */
public class Game {
    
    /** The bird in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** The game screen width */
    private static final int SCREEN_WIDTH = 400;
    
    /** The game screen height */
    private static final int SCREEN_HEIGHT = 400;
    
    /** The interval at which new pipes are generated */
    private static final int PIPE_GENERATION_INTERVAL = 150;
    
    /** The x-position where new pipes are generated */
    private static final double PIPE_GENERATION_X = SCREEN_WIDTH;
    
    /** The current pipe generation counter */
    private int pipeGenerationCounter;
    
    /** Flag indicating if the game is over */
    private boolean gameOver;
    
    /**
     * Constructs a new Game object and initializes all game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.pipeGenerationCounter = 0;
        this.gameOver = false;
    }
    
    /**
     * Starts the game loop.
     * This method runs the main game logic including updating positions,
     * checking collisions, and updating the score.
     */
    public void startGame() {
        // Initialize the first pipe
        pipes.add(new Pipe(PIPE_GENERATION_X));
        
        // Game loop
        while (!gameOver) {
            // Move the bird
            bird.move();
            
            // Move all pipes
            for (Pipe pipe : pipes) {
                pipe.move();
            }
            
            // Generate new pipes periodically
            pipeGenerationCounter++;
            if (pipeGenerationCounter >= PIPE_GENERATION_INTERVAL) {
                pipes.add(new Pipe(PIPE_GENERATION_X));
                pipeGenerationCounter = 0;
            }
            
            // Remove pipes that are off screen
            pipes.removeIf(Pipe::isOffScreen);
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                gameOver = true;
                break;
            }
            
            // Update the score
            scoreBoard.updateScore(pipes);
            
            // Add a small delay to control game speed
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        
        // Game over logic can be added here if needed
        System.out.println("Game Over! Final Score: " + scoreBoard.getScore());
    }
    
    /**
     * Triggers the bird to flap upward.
     * This method is typically called when the player presses a key or clicks.
     */
    public void flap() {
        bird.flap();
    }
    
    /**
     * Gets the current bird in the game.
     *
     * @return the bird
     */
    public Bird getBird() {
        return bird;
    }
    
    /**
     * Gets the list of pipes in the game.
     *
     * @return the list of pipes
     */
    public java.util.List<Pipe> getPipes() {
        return pipes;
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
}