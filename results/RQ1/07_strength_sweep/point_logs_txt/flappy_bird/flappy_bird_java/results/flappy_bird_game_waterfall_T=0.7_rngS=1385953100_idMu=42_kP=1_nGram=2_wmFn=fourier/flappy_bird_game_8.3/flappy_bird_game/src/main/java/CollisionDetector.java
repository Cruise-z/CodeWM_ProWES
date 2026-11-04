/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure collision rules without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int BIRD_WIDTH = 30;
    
    /** Default height of the bird for collision detection */
    private static final int BIRD_HEIGHT = 30;
    
    /** Default width of the pipe for collision detection */
    private static final int PIPE_WIDTH = 50;
    
    /** Default gap size between pipes for collision detection */
    private static final int PIPE_GAP = 150;
    
    /** Default height of the screen for boundary checking */
    private static final int SCREEN_HEIGHT = 400;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird the bird object to check collision for
     * @param pipes the array of pipes to check collision against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird's position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            int pipeX = pipe.getXPosition();
            int pipeTopHeight = pipe.getTopPipeHeight();
            int pipeBottomHeight = pipe.getBottomPipeHeight();
            
            // Check if bird is within the pipe's horizontal range
            if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH) {
                // Check if bird hits top pipe
                if (birdY < pipeTopHeight) {
                    return true;
                }
                
                // Check if bird hits bottom pipe
                if (birdY + BIRD_HEIGHT > SCREEN_HEIGHT - pipeBottomHeight) {
                    return true;
                }
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY < 0 || birdY + BIRD_HEIGHT > SCREEN_HEIGHT) {
            return true;
        }
        
        // No collision detected
        return false;
    }
}