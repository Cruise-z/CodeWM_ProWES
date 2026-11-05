/**
 * Detects collisions between game objects in the Flappy Bird game.
 * Implements pure collision checking rules without side effects.
 */
public class CollisionDetector {
    
    /** Default bird radius for collision detection */
    private static final int DEFAULT_BIRD_RADIUS = 15;
    
    /** Default pipe width for collision detection */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Default gap size for collision detection */
    private static final int DEFAULT_GAP_SIZE = 150;
    
    /** Bird radius for collision detection */
    private final int birdRadius;
    
    /** Pipe width for collision detection */
    private final int pipeWidth;
    
    /** Gap size for collision detection */
    private final int gapSize;
    
    /**
     * Constructs a new CollisionDetector with default properties.
     */
    public CollisionDetector() {
        this(DEFAULT_BIRD_RADIUS, DEFAULT_PIPE_WIDTH, DEFAULT_GAP_SIZE);
    }
    
    /**
     * Constructs a new CollisionDetector with specified properties.
     *
     * @param birdRadius Radius of the bird for collision detection
     * @param pipeWidth Width of the pipe for collision detection
     * @param gapSize Gap size between pipes for collision detection
     */
    public CollisionDetector(int birdRadius, int pipeWidth, int gapSize) {
        this.birdRadius = birdRadius;
        this.pipeWidth = pipeWidth;
        this.gapSize = gapSize;
    }
    
    /**
     * Detects if the bird collides with the pipe.
     *
     * @param birdXPosition X position of the bird
     * @param birdYPosition Y position of the bird
     * @param pipeXPosition X position of the pipe
     * @param topPipeHeight Height of the top pipe
     * @param bottomPipeHeight Height of the bottom pipe
     * @param topPipeY Y position of the top pipe
     * @param bottomPipeY Y position of the bottom pipe
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(int birdXPosition, int birdYPosition, 
                                  int pipeXPosition, int topPipeHeight, int bottomPipeHeight,
                                  int topPipeY, int bottomPipeY) {
        // Check if bird is within pipe's horizontal range
        if (birdXPosition + birdRadius > pipeXPosition && 
            birdXPosition - birdRadius < pipeXPosition + pipeWidth) {
            
            // Check if bird collides with top pipe
            if (birdYPosition - birdRadius < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdYPosition + birdRadius > bottomPipeY) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Detects if the bird collides with the ground or ceiling.
     *
     * @param birdYPosition Y position of the bird
     * @param windowHeight Height of the game window
     * @return true if collision with ground or ceiling detected, false otherwise
     */
    public boolean detectBoundaryCollision(int birdYPosition, int windowHeight) {
        // Check if bird hits the ground or ceiling
        return birdYPosition - birdRadius < 0 || birdYPosition + birdRadius > windowHeight;
    }
}