/**
 * CollisionDetector class handles the detection of collisions between
 * the bird and pipes in the Flappy Bird game.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int DEFAULT_BIRD_WIDTH = 30;
    
    /** Default height of the bird */
    private static final int DEFAULT_BIRD_HEIGHT = 30;
    
    /** Default width of the pipe */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    
    /** Default gap between pipes */
    private static final int DEFAULT_PIPE_GAP = 150;
    
    /**
     * Detects if there is a collision between the bird and a pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        int birdWidth = DEFAULT_BIRD_WIDTH;
        int birdHeight = DEFAULT_BIRD_HEIGHT;
        
        // Get pipe dimensions
        int pipeX = pipe.getXPosition();
        int pipeWidth = DEFAULT_PIPE_WIDTH;
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gap = DEFAULT_PIPE_GAP;
        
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
        int bottomPipeTop = topPipeHeight + gap;
        int bottomPipeBottom = 400; // Assuming game height is 400
        
        // Check collision with top pipe
        if (birdRight > topPipeLeft && 
            birdLeft < topPipeRight && 
            birdBottom > topPipeTop && 
            birdTop < topPipeBottom) {
            return true;
        }
        
        // Check collision with bottom pipe
        if (birdRight > bottomPipeLeft && 
            birdLeft < bottomPipeRight && 
            birdBottom > bottomPipeTop && 
            birdTop < bottomPipeBottom) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}