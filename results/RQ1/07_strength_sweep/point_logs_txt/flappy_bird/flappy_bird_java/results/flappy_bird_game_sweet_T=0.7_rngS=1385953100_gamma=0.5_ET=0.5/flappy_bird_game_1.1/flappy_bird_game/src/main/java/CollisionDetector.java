/**
 * Detects collisions between the bird and pipes or ground in the Flappy Bird game.
 * Implements pure collision rules without any environment dependencies.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int GAME_HEIGHT = 600;
    
    /** The width of the game window */
    private static final int GAME_WIDTH = 800;
    
    /** The height of the bird */
    private static final int BIRD_HEIGHT = 30;
    
    /** The width of the bird */
    private static final int BIRD_WIDTH = 30;
    
    /** The ground level position */
    private static final int GROUND_LEVEL = GAME_HEIGHT - 20;
    
    /**
     * Detects if there is a collision between the bird and pipes or ground.
     * 
     * @param bird The bird object
     * @param pipes The list of pipes
     * @return true if collision detected, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Get bird position
        double birdY = bird.getYPosition();
        double birdX = 100; // Fixed x position for simplicity, assuming bird is at x=100
        
        // Check collision with ground
        if (birdY + BIRD_HEIGHT >= GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (birdY <= 0) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            double pipeX = pipe.getXPosition();
            double topPipeHeight = pipe.getTopPipeHeight();
            double bottomPipeHeight = pipe.getBottomPipeHeight();
            double pipeWidth = pipe.getPipeWidth();
            
            // Check if bird is within pipe's horizontal range
            if (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + pipeWidth) {
                // Check if bird is above top pipe or below bottom pipe
                if (birdY < topPipeHeight || birdY + BIRD_HEIGHT > GROUND_LEVEL - bottomPipeHeight) {
                    return true;
                }
            }
        }
        
        return false;
    }
}