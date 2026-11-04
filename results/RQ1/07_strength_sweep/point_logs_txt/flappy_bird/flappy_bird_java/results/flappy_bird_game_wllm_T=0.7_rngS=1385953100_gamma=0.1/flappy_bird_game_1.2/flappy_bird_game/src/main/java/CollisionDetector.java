/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * It provides methods to check if a collision has occurred.
 */
public class CollisionDetector {
    
    /** Width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    
    /** Height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /** Width of the pipe for collision detection */
    private static final int PIPE_WIDTH = 50;
    
    /** Screen height for boundary checking */
    private static final int SCREEN_HEIGHT = 400;
    
    /**
     * Detect collision between bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
            // Check if bird collides with top pipe
            if (birdY < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_HEIGHT > SCREEN_HEIGHT - bottomPipeHeight) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + BIRD_HEIGHT >= SCREEN_HEIGHT) {
            return true;
        }
        
        return false;
    }
}