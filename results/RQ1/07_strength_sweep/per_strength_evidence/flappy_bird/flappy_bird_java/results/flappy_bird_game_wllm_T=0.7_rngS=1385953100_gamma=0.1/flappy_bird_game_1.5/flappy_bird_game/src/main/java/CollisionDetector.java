/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * This class implements pure rules for detecting collisions in the game.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int DEFAULT_BIRD_WIDTH = 30;
    /** Default height of the bird for collision detection */
    private static final int DEFAULT_BIRD_HEIGHT = 30;
    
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
     * @param birdWidth Width of the bird for collision detection
     * @param birdHeight Height of the bird for collision detection
     */
    public CollisionDetector(int birdWidth, int birdHeight) {
        this.birdWidth = birdWidth;
        this.birdHeight = birdHeight;
    }
    
    /**
     * Detects collision between the bird and pipes.
     * 
     * @param bird Bird object representing the flappy bird
     * @param pipe Pipe object representing the pipe
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and pipe position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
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
        boolean topPipeCollision = birdRight > topPipeLeft && 
                                   birdLeft < topPipeRight && 
                                   birdBottom > topPipeTop && 
                                   birdTop < topPipeBottom;
        
        // Check collision with bottom pipe
        boolean bottomPipeCollision = birdRight > bottomPipeLeft && 
                                      birdLeft < bottomPipeRight && 
                                      birdBottom > bottomPipeTop && 
                                      birdTop < bottomPipeBottom;
        
        // Return true if either pipe collides with bird
        return topPipeCollision || bottomPipeCollision;
    }
}