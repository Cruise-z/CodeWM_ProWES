/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 400;
    
    /** Default width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /** Default radius of the bird (for collision purposes) */
    private static final int BIRD_RADIUS = 15;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird The bird object to check for collisions
     * @param pipes Array of pipe objects to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            int pipeX = pipe.getXPosition();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            int pipeWidth = pipe.getWidth();
            
            // Check if bird is within the horizontal range of the pipe
            if (birdX + BIRD_RADIUS > pipeX && birdX - BIRD_RADIUS < pipeX + pipeWidth) {
                
                // Check if bird collides with top pipe
                if (birdY - BIRD_RADIUS < topPipeHeight) {
                    return true;
                }
                
                // Check if bird collides with bottom pipe
                if (birdY + BIRD_RADIUS > GAME_HEIGHT - bottomPipeHeight) {
                    return true;
                }
            }
            
            // Check if bird hits the ground or ceiling
            if (birdY - BIRD_RADIUS < 0 || birdY + BIRD_RADIUS > GAME_HEIGHT) {
                return true;
            }
        }
        
        return false;
    }
}