/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision rules without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int DEFAULT_BIRD_WIDTH = 34;
    
    /** Default height of the bird */
    private static final int DEFAULT_BIRD_HEIGHT = 24;
    
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Default gap size between pipes */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Width of the bird */
    private final int birdWidth;
    
    /** Height of the bird */
    private final int birdHeight;
    
    /** Width of the pipe */
    private final int pipeWidth;
    
    /** Gap size between pipes */
    private final int gapSize;
    
    /**
     * Constructs a new CollisionDetector with default properties.
     */
    public CollisionDetector() {
        this(DEFAULT_BIRD_WIDTH, DEFAULT_BIRD_HEIGHT, DEFAULT_PIPE_WIDTH, DEFAULT_GAP_SIZE);
    }
    
    /**
     * Constructs a new CollisionDetector with specified properties.
     *
     * @param birdWidth Width of the bird
     * @param birdHeight Height of the bird
     * @param pipeWidth Width of the pipe
     * @param gapSize Gap size between pipes
     */
    public CollisionDetector(int birdWidth, int birdHeight, int pipeWidth, int gapSize) {
        this.birdWidth = birdWidth;
        this.birdHeight = birdHeight;
        this.pipeWidth = pipeWidth;
        this.gapSize = gapSize;
    }
    
    /**
     * Detects if the bird collides with the pipe.
     *
     * @param bird Bird object
     * @param pipe Pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeY = pipe.getBottomPipeY();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird's bounding box intersects with top pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check if bird's bounding box intersects with bottom pipe
        if (birdX + birdWidth > pipeX && 
            birdX < pipeX + pipeWidth &&
            birdY + birdHeight > bottomPipeY) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Detects if the bird hits the ground or ceiling.
     *
     * @param bird Bird object
     * @param groundLevel Y coordinate of the ground
     * @param ceilingLevel Y coordinate of the ceiling
     * @return true if bird hits ground or ceiling, false otherwise
     */
    public boolean detectBoundaryCollision(Bird bird, int groundLevel, int ceilingLevel) {
        int birdY = bird.getYPosition();
        
        // Check if bird hits the ground
        if (birdY + birdHeight > groundLevel) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (birdY < ceilingLevel) {
            return true;
        }
        
        return false;
    }
}