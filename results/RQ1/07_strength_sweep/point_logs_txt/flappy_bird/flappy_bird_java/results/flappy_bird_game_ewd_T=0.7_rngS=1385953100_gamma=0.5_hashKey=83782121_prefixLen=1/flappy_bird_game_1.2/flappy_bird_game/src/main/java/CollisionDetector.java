/**
 * Detects collisions between the bird and pipes or ground/celling in the Flappy Bird game.
 * Implements pure collision rules without any environment dependencies.
 */
public class CollisionDetector {
    
    /** Default height of the game window */
    private static final int GAME_HEIGHT = 400;
    
    /** Default width of the game window */
    private static final int GAME_WIDTH = 400;
    
    /** Default radius of the bird (approximate) */
    private static final int BIRD_RADIUS = 15;
    
    /** Default pipe width */
    private static final int PIPE_WIDTH = 50;
    
    /** Default pipe gap */
    private static final int PIPE_GAP = 150;
    
    /**
     * Detects if the bird collides with any pipe or with the ground or ceiling.
     *
     * @param bird the bird object
     * @param pipes list of pipes to check collision against
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe[] pipes) {
        int birdX = bird.getX();
        int birdY = bird.getY();
        
        // Check collision with ground or ceiling
        if (birdY - BIRD_RADIUS <= 0 || birdY + BIRD_RADIUS >= GAME_HEIGHT) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            int pipeX = pipe.getX();
            int topPipeHeight = pipe.getTopPipeHeight();
            int bottomPipeHeight = pipe.getBottomPipeHeight();
            
            // Check if bird is within pipe's horizontal range
            if (birdX + BIRD_RADIUS > pipeX && birdX - BIRD_RADIUS < pipeX + PIPE_WIDTH) {
                // Check collision with top pipe
                if (birdY - BIRD_RADIUS < topPipeHeight) {
                    return true;
                }
                // Check collision with bottom pipe
                if (birdY + BIRD_RADIUS > GAME_HEIGHT - bottomPipeHeight) {
                    return true;
                }
            }
        }
        
        return false;
    }
}