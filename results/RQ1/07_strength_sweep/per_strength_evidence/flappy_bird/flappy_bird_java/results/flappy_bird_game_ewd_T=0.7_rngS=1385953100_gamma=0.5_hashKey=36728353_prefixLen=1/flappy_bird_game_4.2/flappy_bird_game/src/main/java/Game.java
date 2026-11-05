/**
 * Game class orchestrates the Flappy Bird game logic.
 * It manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** List of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** Collision detector for checking collisions */
    private CollisionDetector collisionDetector;
    
    /** Score board for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is over */
    private boolean gameOver;
    
    /** Flag indicating if the game has started */
    private boolean gameStarted;

    /**
     * Constructor to initialize the game components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.gameOver = false;
        this.gameStarted = false;
    }

    /**
     * Starts the game loop.
     * Initializes the game state and begins the gameplay.
     */
    public void startGame() {
        gameStarted = true;
        
        // Initialize the first pipe
        pipes.add(new Pipe(800));
        
        // Main game loop
        while (!gameOver) {
            // Move the bird
            bird.move();
            
            // Move pipes
            for (int i = 0; i < pipes.size(); i++) {
                Pipe pipe = pipes.get(i);
                pipe.move();
                
                // Remove pipes that are off screen
                if (pipe.isOffScreen()) {
                    pipes.remove(i);
                    i--;
                }
            }
            
            // Generate new pipes periodically
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < 600) {
                pipes.add(new Pipe(800));
            }
            
            // Check for collisions
            if (collisionDetector.detectCollision(bird, pipes)) {
                gameOver = true;
            }
            
            // Update score for passed pipes
            updateScoreForPassedPipes();
            
            // Simulate game delay (in a real implementation, this would be replaced by actual timing)
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    /**
     * Updates the score when the bird passes through a pipe.
     */
    private void updateScoreForPassedPipes() {
        // Check if the bird has passed any pipes
        for (Pipe pipe : pipes) {
            // Simple scoring logic - increase score when bird passes a pipe
            // In a real game, this would involve more complex detection
            if (pipe.getX() + pipe.getWidth() < bird.getX() && 
                !isPipeScored(pipe)) {
                scoreBoard.updateScore();
            }
        }
    }

    /**
     * Helper method to check if a pipe has already contributed to the score.
     * 
     * @param pipe the pipe to check
     * @return true if the pipe has been scored, false otherwise
     */
    private boolean isPipeScored(Pipe pipe) {
        // Placeholder for pipe scoring logic
        // In a real implementation, this could track which pipes have been scored
        return false;
    }

    /**
     * Checks if the game has ended.
     * 
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }

    /**
     * Checks if the game has started.
     * 
     * @return true if the game has started, false otherwise
     */
    public boolean isGameStarted() {
        return gameStarted;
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
        if (gameStarted && !gameOver) {
            bird.flap();
        }
    }
}