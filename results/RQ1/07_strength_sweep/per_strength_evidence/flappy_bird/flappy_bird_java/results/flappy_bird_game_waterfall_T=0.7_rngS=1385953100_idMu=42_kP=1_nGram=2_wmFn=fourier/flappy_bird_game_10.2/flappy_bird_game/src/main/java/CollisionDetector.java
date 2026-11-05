/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 500;
    
    /** Default width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /** Default radius of the bird (for collision purposes) */
    private static final int BIRD_RADIUS = 15;
    
    /**
     * Detects collision between the bird and pipes.
     * 
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe properties
        int pipeX = pipe.getXPosition();
        int pipeWidth = pipe.getWidth();
        int topPipeHeight = pipe.getTopPipeHeight();
        int topPipeY = pipe.getTopPipeY();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int bottomPipeY = pipe.getBottomPipeY();
        
        // Check if bird is within the pipe's horizontal range
        if (birdX + BIRD_RADIUS > pipeX && birdX - BIRD_RADIUS < pipeX + pipeWidth) {
            
            // Check if bird collides with top pipe
            if (birdY - BIRD_RADIUS < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_RADIUS > bottomPipeY) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY - BIRD_RADIUS < 0 || birdY + BIRD_RADIUS > GAME_HEIGHT) {
            return true;
        }
        
        return false;
    }
}