/**
 * CollisionDetector class handles collision detection logic for the Flappy Bird game.
 * It checks for collisions between the bird and pipes, as well as the bird and ground.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int GAME_HEIGHT = 600;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = 550;
    
    /** The bird radius for collision detection */
    private static final double BIRD_RADIUS = 20.0;
    
    /**
     * Detects if there is a collision between the bird and pipes or ground.
     *
     * @param bird the bird object
     * @param pipes the list of pipes
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground
        if (bird.getYPosition() + BIRD_RADIUS > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getYPosition() - BIRD_RADIUS < 0) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            // Get pipe positions
            double pipeX = pipe.getXPosition();
            double topPipeHeight = pipe.getTopPipeHeight();
            double bottomPipeHeight = pipe.getBottomPipeHeight();
            
            // Check if bird is within pipe's horizontal range
            if (pipeX < bird.getYPosition() + BIRD_RADIUS && 
                pipeX + Pipe.getPipeWidth() > bird.getYPosition() - BIRD_RADIUS) {
                
                // Check collision with top pipe
                if (bird.getYPosition() - BIRD_RADIUS < topPipeHeight) {
                    return true;
                }
                
                // Check collision with bottom pipe
                if (bird.getYPosition() + BIRD_RADIUS > 600 - bottomPipeHeight) {
                    return true;
                }
            }
        }
        
        return false;
    }
}