/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the bird for collision detection */
    private static final int DEFAULT_BIRD_HEIGHT = 30;
    /** Default width of the bird for collision detection */
    private static final int DEFAULT_BIRD_WIDTH = 30;
    
    /** Height of the bird */
    private final int birdHeight;
    /** Width of the bird */
    private final int birdWidth;
    
    /**
     * Constructor to initialize the collision detector with default values.
     */
    public CollisionDetector() {
        this(DEFAULT_BIRD_HEIGHT, DEFAULT_BIRD_WIDTH);
    }
    
    /**
     * Constructor to initialize the collision detector with custom values.
     *
     * @param birdHeight Height of the bird
     * @param birdWidth Width of the bird
     */
    public CollisionDetector(int birdHeight, int birdWidth) {
        this.birdHeight = birdHeight;
        this.birdWidth = birdWidth;
    }
    
    /**
     * Detect collision between the bird and pipes.
     *
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and pipe position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int pipeX = pipe.getXPosition();
        int pipeTopHeight = pipe.getTopPipeHeight();
        int pipeBottomHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getWidth();
        int pipeGap = pipe.getGap();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird collides with top pipe
            if (birdY < pipeTopHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + birdHeight > pipeTopHeight + pipeGap) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}