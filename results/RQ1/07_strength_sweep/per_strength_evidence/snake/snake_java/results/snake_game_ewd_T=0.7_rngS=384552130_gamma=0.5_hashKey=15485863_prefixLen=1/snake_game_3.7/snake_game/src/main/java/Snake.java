/**
 * Snake class represents the snake entity in the game.
 * It handles the snake's movement, growth, and position tracking.
 */
public class Snake {
    // Default snake starting position
    private static final int DEFAULT_X = 10;
    private static final int DEFAULT_Y = 10;
    
    // Snake head position
    private int x;
    private int y;
    
    // Snake body segments (excluding head)
    private java.util.List<int[]> body;

    /**
     * Default constructor initializes the snake at the default position.
     */
    public Snake() {
        this.x = DEFAULT_X;
        this.y = DEFAULT_Y;
        this.body = new java.util.ArrayList<>();
    }

    /**
     * Moves the snake one step in the current direction.
     * The head moves forward and the body follows.
     */
    public void move() {
        // Store current head position before moving
        int oldX = x;
        int oldY = y;
        
        // Move head (simplified - in a real game this would be controlled by input)
        x++; // Move right for demo purposes
        
        // Update body segments to follow head
        if (!body.isEmpty()) {
            // Move each body segment to the previous segment's position
            for (int i = body.size() - 1; i > 0; i--) {
                body.set(i, body.get(i - 1));
            }
            
            // Move the first body segment to where the head was
            body.set(0, new int[]{oldX, oldY});
        }
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Add new segment at the end of the body
        if (body.isEmpty()) {
            // If no body segments exist, add one at the position of the head
            body.add(new int[]{x, y});
        } else {
            // Add at the last body segment's position
            int[] lastSegment = body.get(body.size() - 1);
            body.add(new int[]{lastSegment[0], lastSegment[1]});
        }
    }

    /**
     * Gets the current head position of the snake.
     * 
     * @return an array containing [x, y] coordinates of the head
     */
    public int[] getHead() {
        return new int[]{x, y};
    }

    /**
     * Gets the current body segments of the snake.
     * 
     * @return a list of body segments as [x, y] coordinate arrays
     */
    public java.util.List<int[]> getBody() {
        return new java.util.ArrayList<>(body);
    }
}