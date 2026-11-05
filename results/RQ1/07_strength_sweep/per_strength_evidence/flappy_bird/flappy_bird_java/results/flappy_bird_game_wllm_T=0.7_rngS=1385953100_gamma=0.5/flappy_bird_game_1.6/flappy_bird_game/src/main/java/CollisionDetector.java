/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision calculations */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird for collision calculations */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default pipe width for collision calculations */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap size between pipes for collision calculations */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @param screenHeight The height of the game screen
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe, int screenHeight) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        
        // Check if bird is colliding with top pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY < topPipeHeight) {
            return true;
        }
        
        // Check if bird is colliding with bottom pipe
        if (birdX + BIRD_WIDTH > pipeX && 
            birdX < pipeX + PIPE_WIDTH &&
            birdY + BIRD_HEIGHT > screenHeight - bottomPipeHeight) {
            return true;
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY <= 0 || birdY + BIRD_HEIGHT >= screenHeight) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}