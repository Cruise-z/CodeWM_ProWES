/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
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
     * Constructor for CollisionDetector class.
     * Initializes collision detector with default bird dimensions.
     */
    public CollisionDetector() {
        this(DEFAULT_BIRD_HEIGHT, DEFAULT_BIRD_WIDTH);
    }

    /**
     * Constructor for CollisionDetector class with custom bird dimensions.
     *
     * @param birdHeight height of the bird
     * @param birdWidth width of the bird
     */
    public CollisionDetector(int birdHeight, int birdWidth) {
        this.birdHeight = birdHeight;
        this.birdWidth = birdWidth;
    }

    /**
     * Detects if the bird has collided with any pipe.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe properties
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getWidth();
        
        // Define bird bounding box
        int birdLeft = birdX;
        int birdRight = birdX + birdWidth;
        int birdTop = birdY;
        int birdBottom = birdY + birdHeight;
        
        // Define top pipe bounding box
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define bottom pipe bounding box
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = 600 - bottomPipeHeight;
        int bottomPipeBottom = 600;
        
        // Check collision with top pipe
        boolean collisionWithTopPipe = birdRight > topPipeLeft && 
                                      birdLeft < topPipeRight && 
                                      birdBottom > topPipeTop && 
                                      birdTop < topPipeBottom;
        
        // Check collision with bottom pipe
        boolean collisionWithBottomPipe = birdRight > bottomPipeLeft && 
                                          birdLeft < bottomPipeRight && 
                                          birdBottom > bottomPipeTop && 
                                          birdTop < bottomPipeBottom;
        
        return collisionWithTopPipe || collisionWithBottomPipe;
    }
}