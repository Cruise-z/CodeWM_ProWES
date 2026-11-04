/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure rule logic for collision detection.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int DEFAULT_BIRD_WIDTH = 34;
    
    /** Default height of the bird */
    private static final int DEFAULT_BIRD_HEIGHT = 24;
    
    /** Width of the bird */
    private final int birdWidth;
    
    /** Height of the bird */
    private final int birdHeight;
    
    /**
     * Constructor for CollisionDetector class with default values.
     */
    public CollisionDetector() {
        this(DEFAULT_BIRD_WIDTH, DEFAULT_BIRD_HEIGHT);
    }
    
    /**
     * Constructor for CollisionDetector class with custom parameters.
     *
     * @param birdWidth Width of the bird
     * @param birdHeight Height of the bird
     */
    public CollisionDetector(int birdWidth, int birdHeight) {
        this.birdWidth = birdWidth;
        this.birdHeight = birdHeight;
    }
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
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
        
        // Define collision boundaries for the bird
        int birdLeft = birdX;
        int birdRight = birdX + birdWidth;
        int birdTop = birdY;
        int birdBottom = birdY + birdHeight;
        
        // Define collision boundaries for the top pipe
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define collision boundaries for the bottom pipe
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = 600 - bottomPipeHeight;
        int bottomPipeBottom = 600;
        
        // Check for collision with top pipe
        boolean topPipeCollision = birdRight > topPipeLeft && 
                                   birdLeft < topPipeRight && 
                                   birdBottom > topPipeTop && 
                                   birdTop < topPipeBottom;
        
        // Check for collision with bottom pipe
        boolean bottomPipeCollision = birdRight > bottomPipeLeft && 
                                      birdLeft < bottomPipeRight && 
                                      birdBottom > bottomPipeTop && 
                                      birdTop < bottomPipeBottom;
        
        // Return true if either pipe collides with the bird
        return topPipeCollision || bottomPipeCollision;
    }
}