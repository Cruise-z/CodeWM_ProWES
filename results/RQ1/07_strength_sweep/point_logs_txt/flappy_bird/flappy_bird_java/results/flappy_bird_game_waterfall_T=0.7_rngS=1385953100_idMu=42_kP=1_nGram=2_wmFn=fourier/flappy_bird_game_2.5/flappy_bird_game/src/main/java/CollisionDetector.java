/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision calculation */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird for collision calculation */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the pipe for collision calculation */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap between pipes for collision calculation */
    private static final int PIPE_GAP = 150;
    
    /** Default game height for boundary checking */
    private static final int GAME_HEIGHT = 500;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird The bird object whose position is checked for collisions
     * @param pipes Array of pipe objects to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            int pipeX = pipe.getXPosition();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            
            // Check if bird is within pipe horizontal bounds
            if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
                // Check collision with top pipe
                if (birdY < topPipeHeight) {
                    return true;
                }
                
                // Check collision with bottom pipe
                if (birdY + BIRD_HEIGHT > topPipeHeight + PIPE_GAP) {
                    return true;
                }
            }
        }
        
        // Check collision with ground or ceiling
        if (birdY < 0 || birdY + BIRD_HEIGHT > GAME_HEIGHT) {
            return true;
        }
        
        return false;
    }
}