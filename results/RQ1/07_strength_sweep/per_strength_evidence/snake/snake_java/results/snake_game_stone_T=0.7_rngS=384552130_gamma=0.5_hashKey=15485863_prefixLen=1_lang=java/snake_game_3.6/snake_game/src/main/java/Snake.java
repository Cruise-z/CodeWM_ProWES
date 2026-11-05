/**
 * Snake class represents the snake entity in the game.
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
    private int startX;
    private int startY;
    
    /**
     * Constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new int[DEFAULT_LENGTH][2];
        this.direction = 1; // Start moving to the right
        this.startX = 5;
        this.startY = 5;
        
        // Initialize the snake body segments
        for (int i = 0; i < DEFAULT_LENGTH; i++) {
            body[i][0] = startX - i;
            body[i][1] = startY;
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the positions of all body segments accordingly.
     */
    public void move() {
        // Store the last segment position before moving
        int[] tail = {body[body.length - 1][0], body[body.length - 1][1]};
        
        // Move each segment to the position of the previous segment
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Move the head based on the current direction
        switch (direction) {
            case 0: // Up
                body[0][1]--;
                break;
            case 1: // Right
                body[0][0]++;
                break;
            case 2: // Down
                body[0][1]++;
                break;
            case 3: // Left
                body[0][0]--;
                break;
        }
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with increased size
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail position
        newBody[body.length][0] = body[body.length - 1][0];
        newBody[body.length][1] = body[body.length - 1][1];
        
        // Update body reference
        body = newBody;
    }
    
    /**
     * Gets the current position of the snake's head.
     *
     * @return an array containing [x, y] coordinates of the head
     */
    public int[] getHeadPosition() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Gets the positions of all body segments.
     *
     * @return a 2D array where each element represents [x, y] coordinates of a segment
     */
    public int[][] getBodyPositions() {
        return body;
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
            direction = newDirection;
        }
    }
}