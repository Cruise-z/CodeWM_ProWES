/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any side effects.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int DEFAULT_BIRD_WIDTH = 30;
    /** Default height of the bird */
    private static final int DEFAULT_BIRD_HEIGHT = 30;
    
    /** Width of the bird */
    private final int birdWidth;
    /** Height of the bird */
    private final int birdHeight;
    
    /**
     * Constructs a new CollisionDetector with default bird dimensions.
     */
    public CollisionDetector() {
        this(DEFAULT_BIRD_WIDTH, DEFAULT_BIRD_HEIGHT);
    }
    
    /**
     * Constructs a new CollisionDetector with specified bird dimensions.
     *
     * @param birdWidth width of the bird
     * @param birdHeight height of the bird
     */
    public CollisionDetector(int birdWidth, int birdHeight) {
        this.birdWidth = birdWidth;
        this.birdHeight = birdHeight;
    }
    
    /**
     * Detects if the bird collides with a pipe.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getPipeWidth();
        
        // Define the boundaries of the bird
        int birdLeft = birdX;
        int birdRight = birdX + birdWidth;
        int birdTop = birdY;
        int birdBottom = birdY + birdHeight;
        
        // Define the boundaries of the top pipe
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define the boundaries of the bottom pipe
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = 600 - bottomPipeHeight;
        int bottomPipeBottom = 600;
        
        // Check if bird collides with top pipe
        boolean topPipeCollision = birdRight > topPipeLeft && 
                                   birdLeft < topPipeRight && 
                                   birdBottom > topPipeTop && 
                                   birdTop < topPipeBottom;
        
        // Check if bird collides with bottom pipe
        boolean bottomPipeCollision = birdRight > bottomPipeLeft && 
                                      birdLeft < bottomPipeRight && 
                                      birdBottom > bottomPipeTop && 
                                      birdTop < bottomPipeBottom;
        
        // Return true if collision occurs with either pipe
        return topPipeCollision || bottomPipeCollision;
    }
}