/**
 * Detects collisions between the bird and pipes or ground/celling in the Flappy Bird game.
 * This class implements pure collision detection rules without any UI or environment dependencies.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 400;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = WINDOW_HEIGHT - 20;
    
    /** The ceiling level position */
    private static final int CEILING_LEVEL = 0;
    
    /**
     * Detects if there is a collision between the bird and any pipe.
     * 
     * @param bird the bird object
     * @param pipes list of pipes to check collision against
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground
        if (bird.getYPosition() + bird.getHeight() > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getYPosition() < CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with each pipe
        for (Pipe pipe : pipes) {
            // Get pipe boundaries
            double pipeX = pipe.getXPosition();
            double pipeWidth = Pipe.getPipeWidth();
            double topPipeHeight = pipe.getTopPipeHeight();
            double bottomPipeHeight = pipe.getBottomPipeHeight();
            double gapSize = Pipe.getGapSize();
            
            // Calculate bird boundaries
            double birdX = 50; // Fixed x position of bird
            double birdY = bird.getYPosition();
            double birdWidth = bird.getWidth();
            double birdHeight = bird.getHeight();
            
            // Check collision with top pipe
            if (birdX + birdWidth > pipeX && 
                birdX < pipeX + pipeWidth && 
                birdY < topPipeHeight) {
                return true;
            }
            
            // Check collision with bottom pipe
            if (birdX + birdWidth > pipeX && 
                birdX < pipeX + pipeWidth && 
                birdY + birdHeight > GROUND_LEVEL - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }
}