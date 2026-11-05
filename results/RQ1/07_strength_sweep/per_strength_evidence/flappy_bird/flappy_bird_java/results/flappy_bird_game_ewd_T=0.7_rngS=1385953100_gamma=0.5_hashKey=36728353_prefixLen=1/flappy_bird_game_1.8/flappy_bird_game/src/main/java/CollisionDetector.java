/**
 * CollisionDetector class handles the detection of collisions between game entities.
 * It provides methods to check if the bird collides with pipes or the ground/ceiling.
 */
public class CollisionDetector {
    
    /** The height of the game window */
    private static final int WINDOW_HEIGHT = 600;
    
    /** The ground level */
    private static final int GROUND_LEVEL = WINDOW_HEIGHT - 20;
    
    /** The ceiling level */
    private static final int CEILING_LEVEL = 0;

    /**
     * Detects if the bird has collided with any pipes or boundaries.
     *
     * @param bird the bird object
     * @param pipes the list of pipes
     * @return true if collision occurred, false otherwise
     */
    public boolean detectCollision(Bird bird, java.util.List<Pipe> pipes) {
        // Check collision with ground
        if (bird.getY() + bird.getHeight() > GROUND_LEVEL) {
            return true;
        }
        
        // Check collision with ceiling
        if (bird.getY() < CEILING_LEVEL) {
            return true;
        }
        
        // Check collision with pipes
        for (Pipe pipe : pipes) {
            if (isBirdCollidingWithPipe(bird, pipe)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to determine if the bird is colliding with a specific pipe.
     *
     * @param bird the bird object
     * @param pipe the pipe object
     * @return true if collision occurred, false otherwise
     */
    private boolean isBirdCollidingWithPipe(Bird bird, Pipe pipe) {
        // Get bird coordinates
        double birdX = bird.getX();
        double birdY = bird.getY();
        int birdWidth = bird.getWidth();
        int birdHeight = bird.getHeight();
        
        // Get pipe coordinates
        double pipeX = pipe.getX();
        int pipeWidth = pipe.getWidth();
        double topPipeHeight = pipe.getTopHeight();
        double bottomPipeHeight = pipe.getBottomHeight();
        
        // Check if bird is within pipe's horizontal range
        if (birdX + birdWidth > pipeX && birdX < pipeX + pipeWidth) {
            // Check if bird is above top pipe or below bottom pipe
            if (birdY < topPipeHeight || birdY + birdHeight > GROUND_LEVEL - bottomPipeHeight) {
                return true;
            }
        }
        
        return false;
    }
}