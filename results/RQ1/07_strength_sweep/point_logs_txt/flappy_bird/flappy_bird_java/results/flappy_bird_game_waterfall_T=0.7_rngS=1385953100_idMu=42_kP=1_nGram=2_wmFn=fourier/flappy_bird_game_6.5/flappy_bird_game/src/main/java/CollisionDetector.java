/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default height of the game screen */
    private static final int SCREEN_HEIGHT = 500;
    
    /** Default width of the game screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Default size of the bird */
    private static final int BIRD_SIZE = 30;
    
    /** Default size of the pipe */
    private static final int PIPE_WIDTH = 50;
    
    /**
     * Detects collision between the bird and pipes.
     * 
     * @param bird The bird object in the game
     * @param pipe The pipe object in the game
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int pipeTopHeight = pipe.getTopPipeHeight();
        int pipeBottomHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getWidth();
        
        // Check if bird is within the horizontal range of the pipe
        if (birdX + BIRD_SIZE > pipeX && birdX < pipeX + pipeWidth) {
            
            // Check if bird hits the top pipe
            if (birdY < pipeTopHeight) {
                return true;
            }
            
            // Check if bird hits the bottom pipe
            if (birdY + BIRD_SIZE > SCREEN_HEIGHT - pipeBottomHeight) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY < 0 || birdY + BIRD_SIZE > SCREEN_HEIGHT) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}