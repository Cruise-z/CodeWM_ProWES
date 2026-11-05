/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int DEFAULT_BIRD_WIDTH = 30;
    
    /** Default height of the bird for collision detection */
    private static final int DEFAULT_BIRD_HEIGHT = 30;
    
    /** Default width of the pipe for collision detection */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Default gap size between pipes for collision detection */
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
     * Constructs a new CollisionDetector with default settings.
     */
    public CollisionDetector() {
        this(DEFAULT_BIRD_WIDTH, DEFAULT_BIRD_HEIGHT, DEFAULT_PIPE_WIDTH, DEFAULT_GAP_SIZE);
    }

    /**
     * Constructs a new CollisionDetector with specified settings.
     *
     * @param birdWidth width of the bird for collision detection
     * @param birdHeight height of the bird for collision detection
     * @param pipeWidth width of the pipe for collision detection
     * @param gapSize gap size between pipes for collision detection
     */
    public CollisionDetector(int birdWidth, int birdHeight, int pipeWidth, int gapSize) {
        this.birdWidth = birdWidth;
        this.birdHeight = birdHeight;
        this.pipeWidth = pipeWidth;
        this.gapSize = gapSize;
    }

    /**
     * Detects if the bird has collided with a pipe.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Define bird's bounding box
        int birdLeft = birdX;
        int birdRight = birdX + birdWidth;
        int birdTop = birdY;
        int birdBottom = birdY + birdHeight;
        
        // Define top pipe's bounding box
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define bottom pipe's bounding box
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = topPipeHeight + gapSize;
        int bottomPipeBottom = topPipeHeight + gapSize + bottomPipeHeight;
        
        // Check collision with top pipe
        boolean topPipeCollision = 
            birdRight > topPipeLeft && 
            birdLeft < topPipeRight && 
            birdBottom > topPipeTop && 
            birdTop < topPipeBottom;
            
        // Check collision with bottom pipe
        boolean bottomPipeCollision = 
            birdRight > bottomPipeLeft && 
            birdLeft < bottomPipeRight && 
            birdBottom > bottomPipeTop && 
            birdTop < bottomPipeBottom;
            
        return topPipeCollision || bottomPipeCollision;
    }
}