/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int DEFAULT_BIRD_WIDTH = 34;
    
    /** Default height of the bird for collision detection */
    private static final int DEFAULT_BIRD_HEIGHT = 24;
    
    /** Width of the bird */
    private final int birdWidth;
    
    /** Height of the bird */
    private final int birdHeight;

    /**
     * Constructor for CollisionDetector class.
     * Initializes the collision detector with default bird dimensions.
     */
    public CollisionDetector() {
        this.birdWidth = DEFAULT_BIRD_WIDTH;
        this.birdHeight = DEFAULT_BIRD_HEIGHT;
    }

    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird The bird object to check collision for
     * @param pipe The pipe object to check collision against
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and pipe position
        double birdX = bird.getXPosition();
        double birdY = bird.getYPosition();
        double pipeX = pipe.getXPosition();
        double topPipeHeight = pipe.getTopPipeHeight();
        double bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check collision with top pipe
        boolean topPipeCollision = birdY < topPipeHeight && 
                                  birdX + birdWidth > pipeX && 
                                  birdX < pipeX + pipe.getWidth();
        
        // Check collision with bottom pipe
        boolean bottomPipeCollision = birdY + birdHeight > 300 - bottomPipeHeight && 
                                     birdX + birdWidth > pipeX && 
                                     birdX < pipeX + pipe.getWidth();
        
        // Return true if either collision occurred
        return topPipeCollision || bottomPipeCollision;
    }
}