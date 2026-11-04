/**
 * Detects collisions between the bird and pipes in the Flappy Bird game.
 * Implements pure collision detection logic without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the game screen */
    private static final int SCREEN_HEIGHT = 400;
    
    /** Default width of the game screen */
    private static final int SCREEN_WIDTH = 400;
    
    /** Default radius of the bird (approximate for collision detection) */
    private static final int BIRD_RADIUS = 15;
    
    /**
     * Detects if the bird has collided with any pipe or the ground/ceiling.
     * 
     * @param bird The bird object
     * @param pipes List of pipes to check collision against
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Get bird position
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Check collision with ground or ceiling
        if (birdY - BIRD_RADIUS <= 0 || birdY + BIRD_RADIUS >= SCREEN_HEIGHT) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            int pipeX = pipe.getXPosition();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            int pipeWidth = pipe.getPipeWidth();
            
            // Check if bird is within pipe's horizontal range
            if (birdX + BIRD_RADIUS > pipeX && birdX - BIRD_RADIUS < pipeX + pipeWidth) {
                // Check collision with top pipe
                if (birdY - BIRD_RADIUS < topPipeHeight) {
                    return true;
                }
                
                // Check collision with bottom pipe
                if (birdY + BIRD_RADIUS > SCREEN_HEIGHT - bottomPipeHeight) {
                    return true;
                }
            }
        }
        
        return false;
    }
}