/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides information about the snake's state.
 */
public class Snake {
    // Default initial position of the snake head
    private static final int DEFAULT_HEAD_X = 10;
    private static final int DEFAULT_HEAD_Y = 10;
    
    // Current position of the snake head
    private int headX;
    private int headY;
    
    // Snake body segments (excluding head)
    private java.util.List<int[]> body;

    /**
     * Constructor initializes the snake with default position.
     */
    public Snake() {
        this.headX = DEFAULT_HEAD_X;
        this.headY = DEFAULT_HEAD_Y;
        this.body = new java.util.ArrayList<>();
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the body follows.
     */
    public void move() {
        // Store current head position for body movement
        int prevHeadX = headX;
        int prevHeadY = headY;
        
        // Move head one step forward (simplified - in a real game, this would depend on direction)
        // For this implementation, we'll move right
        headX++;
        
        // Update body positions
        // First, move the last body segment to the previous head position
        if (!body.isEmpty()) {
            int[] lastSegment = body.remove(body.size() - 1);
            lastSegment[0] = prevHeadX;
            lastSegment[1] = prevHeadY;
            body.add(0, lastSegment);
        }
    }

    /**
     * Increases the length of the snake by adding a new body segment.
     * The new segment is added at the tail position.
     */
    public void grow() {
        // Add a new body segment at the tail (current last segment)
        if (!body.isEmpty()) {
            int[] tail = body.get(body.size() - 1);
            body.add(new int[]{tail[0], tail[1]});
        } else {
            // If no body segments exist, add segment at the head's previous position
            body.add(new int[]{headX - 1, headY});
        }
    }

    /**
     * Gets the current position of the snake head.
     *
     * @return an array containing [x, y] coordinates of the head
     */
    public int[] getHeadPosition() {
        return new int[]{headX, headY};
    }
}