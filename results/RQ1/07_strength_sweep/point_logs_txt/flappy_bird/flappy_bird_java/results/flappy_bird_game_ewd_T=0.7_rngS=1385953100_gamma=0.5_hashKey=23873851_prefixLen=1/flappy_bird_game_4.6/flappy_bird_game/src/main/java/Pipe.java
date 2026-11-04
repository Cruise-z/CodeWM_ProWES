/**
 * Represents a pipe in the Flappy Bird game.
 * Handles pipe generation, movement, and positioning.
 */
public class Pipe {
    /** Default gap between top and bottom pipes */
    private static final int DEFAULT_GAP = 150;
    /** Default pipe width */
    private static final int DEFAULT_PIPE_WIDTH = 60;
    /** Default speed at which pipes move */
    private static final int DEFAULT_PIPE_SPEED = 3;
    /** Default x position where pipes start */
    private static final int DEFAULT_PIPE_START_X = 400;
    /** Default height of the screen */
    private static final int DEFAULT_SCREEN_HEIGHT = 600;

    /** X position of the pipe */
    private int x;
    /** Height of the top pipe */
    private int topPipeHeight;
    /** Height of the bottom pipe */
    private int bottomPipeHeight;
    /** Gap between top and bottom pipes */
    private final int gap;
    /** Width of the pipe */
    private final int width;
    /** Speed of the pipe movement */
    private final int speed;
    /** Flag indicating if the pipe has passed the bird */
    private boolean passedBird;

    /**
     * Constructor creates a new pipe with default properties.
     */
    public Pipe() {
        this.x = DEFAULT_PIPE_START_X;
        this.gap = DEFAULT_GAP;
        this.width = DEFAULT_PIPE_WIDTH;
        this.speed = DEFAULT_PIPE_SPEED;
        this.passedBird = false;
        generate();
    }

    /**
     * Generates new random pipe heights.
     */
    public void generate() {
        // Generate a random height for the top pipe (between 50 and 400)
        int maxTopHeight = DEFAULT_SCREEN_HEIGHT - gap - 50;
        this.topPipeHeight = (int) (Math.random() * maxTopHeight) + 50;
        this.bottomPipeHeight = DEFAULT_SCREEN_HEIGHT - topPipeHeight - gap;
        this.passedBird = false;
    }

    /**
     * Moves the pipe to the left based on its speed.
     */
    public void move() {
        x -= speed;
    }

    /**
     * Checks if the pipe has moved off the screen.
     *
     * @return true if pipe is off-screen to the left, false otherwise
     */
    public boolean isOffScreen() {
        return x + width < 0;
    }

    /**
     * Checks if the bird has passed the pipe.
     *
     * @param birdX x position of the bird
     * @return true if bird has passed the pipe, false otherwise
     */
    public boolean hasPassedBird(int birdX) {
        if (!passedBird && birdX > x + width) {
            passedBird = true;
            return true;
        }
        return false;
    }

    /**
     * Gets the x position of the pipe.
     *
     * @return x position
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the height of the top pipe.
     *
     * @return top pipe height
     */
    public int getTopPipeHeight() {
        return topPipeHeight;
    }

    /**
     * Gets the height of the bottom pipe.
     *
     * @return bottom pipe height
     */
    public int getBottomPipeHeight() {
        return bottomPipeHeight;
    }

    /**
     * Gets the width of the pipe.
     *
     * @return pipe width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the gap between top and bottom pipes.
     *
     * @return pipe gap
     */
    public int getGap() {
        return gap;
    }

    /**
     * Checks if the bird collides with this pipe.
     *
     * @param birdX x position of the bird
     * @param birdY y position of the bird
     * @param birdRadius radius of the bird
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(int birdX, int birdY, int birdRadius) {
        // Check collision with top pipe
        if (birdX + birdRadius > x && birdX - birdRadius < x + width &&
            birdY - birdRadius < topPipeHeight) {
            return true;
        }

        // Check collision with bottom pipe
        if (birdX + birdRadius > x && birdX - birdRadius < x + width &&
            birdY + birdRadius > topPipeHeight + gap) {
            return true;
        }

        return false;
    }
}