/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision rules without any UI or environment dependencies.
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
    private int birdWidth;
    
    /** Height of the bird */
    private int birdHeight;
    
    /** Width of the pipe */
    private int pipeWidth;
    
    /** Gap size between pipes */
    private int gapSize;

    /**
     * Constructor initializes the collision detector with default values.
     */
    public CollisionDetector() {
        this.birdWidth = DEFAULT_BIRD_WIDTH;
        this.birdHeight = DEFAULT_BIRD_HEIGHT;
        this.pipeWidth = DEFAULT_PIPE_WIDTH;
        this.gapSize = DEFAULT_GAP_SIZE;
    }

    /**
     * Detects if the bird has collided with any pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's properties
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getPipeWidth();
        int gapSize = pipe.getGapSize();
        
        // Define bird's hitbox boundaries
        int birdLeft = birdX;
        int birdRight = birdX + birdWidth;
        int birdTop = birdY;
        int birdBottom = birdY + birdHeight;
        
        // Define top pipe boundaries
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define bottom pipe boundaries
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = 400 - bottomPipeHeight;
        int bottomPipeBottom = 400;
        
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