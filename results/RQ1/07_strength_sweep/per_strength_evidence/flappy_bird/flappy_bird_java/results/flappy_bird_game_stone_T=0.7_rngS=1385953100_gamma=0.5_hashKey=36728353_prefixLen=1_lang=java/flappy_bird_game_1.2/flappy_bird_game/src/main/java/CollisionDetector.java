/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int DEFAULT_BIRD_WIDTH = 34;
    /** Default height of the bird */
    private static final int DEFAULT_BIRD_HEIGHT = 24;
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Width of the bird */
    private final int birdWidth;
    /** Height of the bird */
    private final int birdHeight;
    /** Width of the pipe */
    private final int pipeWidth;

    /**
     * Constructs a new CollisionDetector with default dimensions.
     */
    public CollisionDetector() {
        this(DEFAULT_BIRD_WIDTH, DEFAULT_BIRD_HEIGHT, DEFAULT_PIPE_WIDTH);
    }

    /**
     * Constructs a new CollisionDetector with specified dimensions.
     *
     * @param birdWidth width of the bird
     * @param birdHeight height of the bird
     * @param pipeWidth width of the pipe
     */
    public CollisionDetector(int birdWidth, int birdHeight, int pipeWidth) {
        this.birdWidth = birdWidth;
        this.birdHeight = birdHeight;
        this.pipeWidth = pipeWidth;
    }

    /**
     * Detects if there is a collision between the bird and a pipe.
     *
     * @param birdX x position of the bird
     * @param birdY y position of the bird
     * @param pipeX x position of the pipe
     * @param topPipeY y position of the top pipe
     * @param topPipeHeight height of the top pipe
     * @param bottomPipeY y position of the bottom pipe
     * @param bottomPipeHeight height of the bottom pipe
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(int birdX, int birdY, int pipeX, int topPipeY, int topPipeHeight, 
                                   int bottomPipeY, int bottomPipeHeight) {
        // Check if bird is within the horizontal bounds of the pipe
        if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            // Check if bird collides with bottom pipe
            if (birdY + birdHeight > bottomPipeY) {
                return true;
            }
        }
        return false;
    }

    /**
     * Detects if the bird has hit the ground or ceiling.
     *
     * @param birdY y position of the bird
     * @param groundLevel y position of the ground
     * @param ceilingLevel y position of the ceiling
     * @return true if bird hits ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(int birdY, int groundLevel, int ceilingLevel) {
        return birdY <= ceilingLevel || birdY + birdHeight >= groundLevel;
    }
}