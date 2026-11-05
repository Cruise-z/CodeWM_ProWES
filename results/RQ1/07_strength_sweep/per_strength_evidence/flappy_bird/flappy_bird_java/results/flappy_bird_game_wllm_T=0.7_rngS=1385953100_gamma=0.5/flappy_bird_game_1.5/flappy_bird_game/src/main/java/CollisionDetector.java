/**
 * CollisionDetector class handles the detection of collisions between the bird and pipes.
 * It implements pure rule logic for determining game over conditions.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int GAME_WINDOW_HEIGHT = 400;
    
    /** Default width of the game window */
    private static final int GAME_WINDOW_WIDTH = 400;
    
    /** Default radius of the bird (used for collision detection) */
    private static final int BIRD_RADIUS = 15;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getPipeWidth();
        
        // Check if bird is within the horizontal bounds of the pipe
        if (birdX + BIRD_RADIUS > pipeX && birdX - BIRD_RADIUS < pipeX + pipeWidth) {
            
            // Check if bird collides with top pipe
            if (birdY - BIRD_RADIUS < topPipeHeight) {
                return true;
            }
            
            // Check if bird collides with bottom pipe
            if (birdY + BIRD_RADIUS > GAME_WINDOW_HEIGHT - bottomPipeHeight) {
                return true;
            }
        }
        
        // Check if bird hits the ground or ceiling
        if (birdY - BIRD_RADIUS < 0 || birdY + BIRD_RADIUS > GAME_WINDOW_HEIGHT) {
            return true;
        }
        
        return false;
    }
}