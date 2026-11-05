/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default width of the bird */
    private static final int BIRD_WIDTH = 34;
    
    /** Default height of the bird */
    private static final int BIRD_HEIGHT = 24;
    
    /** Default width of the pipe */
    private static final int PIPE_WIDTH = 52;
    
    /** Default top pipe height */
    private static final int TOP_PIPE_HEIGHT = 200;
    
    /** Default bottom pipe height */
    private static final int BOTTOM_PIPE_HEIGHT = 200;
    
    /** Default gap size between pipes */
    private static final int GAP_SIZE = 150;
    
    /** Default game height */
    private static final int GAME_HEIGHT = 500;
    
    /**
     * Detects collision between the bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int gapSize = pipe.getGapSize();
        
        // Check if bird collides with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check if bird collides with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY + BIRD_HEIGHT > topPipeHeight + gapSize) {
            return true;
        }
        
        // Check if bird hits the ground
        if (birdY + BIRD_HEIGHT > GAME_HEIGHT) {
            return true;
        }
        
        // Check if bird hits the ceiling
        if (birdY < 0) {
            return true;
        }
        
        return false;
    }
}