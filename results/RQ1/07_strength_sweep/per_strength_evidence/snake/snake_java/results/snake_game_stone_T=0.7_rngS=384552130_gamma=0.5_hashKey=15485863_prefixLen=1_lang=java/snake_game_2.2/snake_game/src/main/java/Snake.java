/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default snake initial length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as an array of coordinates
    private int[][] body;
    
    // Current direction of the snake (0: up, 1: right, 2: down, 3: left)
    private int direction;
    
    // Initial snake head position
    private static final int[] INITIAL_HEAD = {10, 10};

    /**
     * Constructor initializes the snake with default values.
     * Creates a snake with initial length and position.
     */
    public Snake() {
        this.body = new int[INITIAL_LENGTH][2];
        this.direction = 1; // Start moving to the right
        
        // Initialize the snake body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = INITIAL_HEAD[0] - i;
            body[i][1] = INITIAL_HEAD[1];
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the positions of all body segments accordingly.
     */
    public void move() {
        // Store the current head position
        int[] newHead = {body[0][0], body[0][1]};
        
        // Calculate new head position based on direction
        switch (direction) {
            case 0: // Up
                newHead[1]--;
                break;
            case 1: // Right
                newHead[0]++;
                break;
            case 2: // Down
                newHead[1]++;
                break;
            case 3: // Left
                newHead[0]--;
                break;
        }
        
        // Shift all body segments one position forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Set the new head position
        body[0][0] = newHead[0];
        body[0][1] = newHead[1];
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     * The new segment is added in the same position as the last segment.
     */
    public void grow() {
        // Create a new array with one additional segment
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail (same position as last segment)
        newBody[body.length][0] = body[body.length - 1][0];
        newBody[body.length][1] = body[body.length - 1][1];
        
        // Replace the old body with the new one
        this.body = newBody;
    }

    /**
     * Gets the head position of the snake.
     *
     * @return an array containing [x, y] coordinates of the head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param newDirection the new direction (0: up, 1: right, 2: down, 3: left)
     */
    public void setDirection(int newDirection) {
        // Prevent 180-degree turns
        if ((direction == 0 && newDirection != 2) ||
            (direction == 1 && newDirection != 3) ||
            (direction == 2 && newDirection != 0) ||
            (direction == 3 && newDirection != 1)) {
            this.direction = newDirection;
        }
    }
}