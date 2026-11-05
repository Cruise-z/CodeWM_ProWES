/**
 * Snake represents the player's snake in the game.
 * It handles the snake's movement, growth, and position tracking.
 */
public class Snake {
    // Default snake length
    private static final int DEFAULT_LENGTH = 3;
    
    // Snake body segments represented as coordinates
    private int[][] body;
    
    // Current direction of the snake (0: up, 1: right, 2: down, 3: left)
    private int direction;
    
    // Initial snake position
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;

    /**
     * Initializes the snake with a default length and position.
     * The snake starts at the center of the map facing right.
     */
    public Snake() {
        this.body = new int[DEFAULT_LENGTH][2];
        this.direction = 1; // Start moving right
        
        // Initialize snake body segments
        for (int i = 0; i < DEFAULT_LENGTH; i++) {
            body[i][0] = INITIAL_X - i; // X coordinate decreases as we go back along the body
            body[i][1] = INITIAL_Y;     // Y coordinate remains the same
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the position of each segment based on the previous segment's position.
     */
    public void move() {
        // Store the current head position
        int headX = body[0][0];
        int headY = body[0][1];
        
        // Calculate new head position based on direction
        switch (direction) {
            case 0: // Up
                headY--;
                break;
            case 1: // Right
                headX++;
                break;
            case 2: // Down
                headY++;
                break;
            case 3: // Left
                headX--;
                break;
        }
        
        // Shift all body segments forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Set new head position
        body[0][0] = headX;
        body[0][1] = headY;
    }

    /**
     * Increases the length of the snake by adding a new segment at the tail.
     * The new segment is added in the same position as the current tail segment.
     */
    public void grow() {
        // Create a new array with one additional slot
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail (same position as last segment)
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace the old body with the new one
        body = newBody;
    }

    /**
     * Gets the current head position of the snake.
     *
     * @return An array containing [x, y] coordinates of the snake's head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param newDirection The new direction (0: up, 1: right, 2: down, 3: left)
     */
    public void setDirection(int newDirection) {
        // Prevent 180-degree turns
        if ((direction == 0 && newDirection != 2) ||
            (direction == 1 && newDirection != 3) ||
            (direction == 2 && newDirection != 0) ||
            (direction == 3 && newDirection != 1)) {
            direction = newDirection;
        }
    }
}