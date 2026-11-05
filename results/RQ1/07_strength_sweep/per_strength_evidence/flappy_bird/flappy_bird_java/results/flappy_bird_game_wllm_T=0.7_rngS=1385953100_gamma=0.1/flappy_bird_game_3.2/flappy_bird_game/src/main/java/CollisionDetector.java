/**
 * CollisionDetector class handles collision detection between the bird and pipes.
 * This class implements pure rules for detecting collisions in the game.
 */
public class CollisionDetector {
    
    /** Default width of the bird for collision detection */
    private static final int DEFAULT_BIRD_WIDTH = 30;
    /** Default height of the bird for collision detection */
    private static final int DEFAULT_BIRD_HEIGHT = 30;
    /** Default width of the pipes for collision detection */
    private static final int DEFAULT_PIPE_WIDTH = 50;
    /** Default gap between pipes for collision detection */
    private static final int DEFAULT_PIPE_GAP = 150;
    
    /**
     * Detects collision between the bird and pipes.
     * 
     * @param bird The bird object
     * @param pipe The pipe object
     * @return true if collision occurs, false otherwise
     */
    public boolean detectCollision(Bird bird, Pipe pipe) {
        // Get bird's position and dimensions
        int birdX = bird.getXPosition();
        int birdY = bird.getYPosition();
        
        // Get pipe's position and dimensions
        int pipeX = pipe.getXPosition();
        int topPipeHeight = pipe.getTopPipeHeight();
        int bottomPipeHeight = pipe.getBottomPipeHeight();
        int pipeWidth = pipe.getWidth();
        
        // Define bird's hitbox
        int birdLeft = birdX;
        int birdRight = birdX + DEFAULT_BIRD_WIDTH;
        int birdTop = birdY;
        int birdBottom = birdY + DEFAULT_BIRD_HEIGHT;
        
        // Define top pipe hitbox
        int topPipeLeft = pipeX;
        int topPipeRight = pipeX + pipeWidth;
        int topPipeTop = 0;
        int topPipeBottom = topPipeHeight;
        
        // Define bottom pipe hitbox
        int bottomPipeLeft = pipeX;
        int bottomPipeRight = pipeX + pipeWidth;
        int bottomPipeTop = 400 - bottomPipeHeight;
        int bottomPipeBottom = 400;
        
        // Check collision with top pipe
        boolean topPipeCollision = birdRight > topPipeLeft && 
                                   birdLeft < topPipeRight && 
                                   birdBottom > topPipeTop && 
                                   birdTop < topPipeBottom;
        
        // Check collision with bottom pipe
        boolean bottomPipeCollision = birdRight > bottomPipeLeft && 
                                      birdLeft < bottomPipeRight && 
                                      birdBottom > bottomPipeTop && 
                                      birdTop < bottomPipeBottom;
        
        // Return true if either pipe collides with bird
        return topPipeCollision || bottomPipeCollision;
    }
}