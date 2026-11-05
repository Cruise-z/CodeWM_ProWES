/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default height of the game screen */
    private static final int SCREEN_HEIGHT = 400;
    
    /** Default width of the game screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Default size of the bird */
    private static final int BIRD_SIZE = 20;
    
    /**
     * Detects if there is a collision between the bird and pipes.
     * 
     * @param bird the bird object in the game
     * @param pipes the list of pipes in the game
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Check collision with ground or ceiling
        if (birdY <= 0 || birdY >= SCREEN_HEIGHT - BIRD_SIZE) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Skip null pipes
            if (pipe == null) {
                continue;
            }
            
            int pipeX = pipe.getXPosition();
            int pipeWidth = pipe.getWidth();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            int gap = pipe.getGap();
            
            // Check if bird is within the horizontal range of the pipe
            if (birdX + BIRD_SIZE > pipeX && birdX < pipeX + pipeWidth) {
                // Check if bird hits top pipe
                if (birdY < topPipeHeight) {
                    return true;
                }
                
                // Check if bird hits bottom pipe
                if (birdY + BIRD_SIZE > SCREEN_HEIGHT - bottomPipeHeight) {
                    return true;
                }
            }
        }
        
        // No collision detected
        return false;
    }
}