/**
 * Game orchestrates the core game logic for Flappy Bird.
 * This class manages the bird, pipes, collision detection, and scoring.
 */
public class Game {
    /** The bird entity in the game */
    private Bird bird;
    
    /** The list of pipes in the game */
    private java.util.List<Pipe> pipes;
    
    /** The collision detector for checking game collisions */
    private CollisionDetector collisionDetector;
    
    /** The scoreboard for tracking the player's score */
    private ScoreBoard scoreBoard;
    
    /** Flag indicating if the game is over */
    private boolean gameOver;
    
    /** The initial x position for pipes */
    private static final double INITIAL_PIPE_X = 400.0;
    
    /** The distance between consecutive pipes */
    private static final double PIPE_GAP_X = 200.0;

    /**
     * Creates a new game instance with initialized components.
     */
    public Game() {
        this.bird = new Bird();
        this.pipes = new java.util.ArrayList<>();
        this.collisionDetector = new CollisionDetector();
        this.scoreBoard = new ScoreBoard();
        this.gameOver = false;
        
        // Add the first pipe
        this.pipes.add(new Pipe(INITIAL_PIPE_X));
    }

    /**
     * Starts the game loop.
     * This method controls the game flow including bird movement,
     * pipe generation and movement, collision detection, and score updates.
     */
    public void startGame() {
        // In a real implementation, this would contain a game loop
        // For now, we'll simulate a single frame of gameplay
        
        // Move the bird
        bird.move();
        
        // Move all pipes
        for (Pipe pipe : pipes) {
            pipe.move();
        }
        
        // Generate new pipes as needed
        generateNewPipes();
        
        // Check for collisions
        checkCollisions();
        
        // Update score if bird passed a pipe
        updateScore();
    }

    /**
     * Generates new pipes when necessary.
     * Adds a new pipe when the last pipe is at a certain distance from the bird.
     */
    private void generateNewPipes() {
        Pipe lastPipe = pipes.get(pipes.size() - 1);
        if (lastPipe.getX() + lastPipe.getWidth() < INITIAL_PIPE_X + PIPE_GAP_X) {
            pipes.add(new Pipe(INITIAL_PIPE_X + PIPE_GAP_X));
        }
    }

    /**
     * Checks for collisions between the bird and pipes or boundaries.
     */
    private void checkCollisions() {
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            if (collisionDetector.detectPipeCollision(bird, pipe)) {
                gameOver = true;
                break;
            }
        }
        
        // Check collision with ground or ceiling
        if (collisionDetector.detectGroundOrCeilingCollision(bird)) {
            gameOver = true;
        }
    }

    /**
     * Updates the score when the bird passes through a pipe.
     */
    private void updateScore() {
        // For simplicity, we'll assume the bird passes the first pipe
        // In a full implementation, this would check if the bird has passed a pipe
        if (!pipes.isEmpty()) {
            Pipe firstPipe = pipes.get(0);
            if (firstPipe.getX() + firstPipe.getWidth() < 50) { // Bird's x position
                scoreBoard.updateScore();
            }
        }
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
     * Gets the collision detector used in the game.
     *
     * @return the collision detector
     */
    public CollisionDetector getCollisionDetector() {
        return collisionDetector;
    }

    /**
     * Gets the scoreboard for the game.
     *
     * @return the scoreboard
     */
    public ScoreBoard getScoreBoard() {
        return scoreBoard;
    }

    /**
     * Gets the game over status.
     *
     * @return true if the game is over, false otherwise
     */
    public boolean isGameOver() {
        return gameOver;
    }
}