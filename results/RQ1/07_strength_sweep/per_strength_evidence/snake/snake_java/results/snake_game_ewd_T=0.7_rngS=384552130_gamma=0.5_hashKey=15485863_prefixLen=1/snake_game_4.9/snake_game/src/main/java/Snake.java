/**
 * Snake class represents the snake entity in the game.
 * It handles the snake's movement, growth, and position tracking.
 */
public class Snake {
    // Default initial length of the snake
    private static final int INITIAL_LENGTH = 3;
    
    // Direction constants for snake movement
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    // Current direction of the snake
    private Direction currentDirection;
    
    // Snake body segments represented as coordinates
    private int[][] body;
    
    // Current length of the snake
    private int length;
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.currentDirection = Direction.RIGHT;
        this.body = new int[INITIAL_LENGTH][2];
        this.length = INITIAL_LENGTH;
        
        // Initialize snake at the center of the map
        int startX = 10;
        int startY = 10;
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = startX - i;  // X coordinates
            body[i][1] = startY;      // Y coordinates
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the positions of all body segments.
     */
    public void move() {
        // Store the last segment's position before moving
        int[] tail = {body[length - 1][0], body[length - 1][1]};
        
        // Move each segment to the position of the previous segment
        for (int i = length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Move the head based on current direction
        switch (currentDirection) {
            case UP:
                body[0][1]--;
                break;
            case DOWN:
                body[0][1]++;
                break;
            case LEFT:
                body[0][0]--;
                break;
            case RIGHT:
                body[0][0]++;
                break;
        }
    }
    
    /**
     * Increases the length of the snake by one segment.
     * Adds a new segment at the tail position.
     */
    public void grow() {
        // Create a new array with increased size
        int[][] newBody = new int[length + 1][2];
        
        // Copy existing segments
        for (int i = 0; i < length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the end (tail position)
        newBody[length][0] = body[length - 1][0];
        newBody[length][1] = body[length - 1][1];
        
        // Update body and length
        body = newBody;
        length++;
    }
    
    /**
     * Resets the snake to its initial state.
     * Reinitializes the snake with default values.
     */
    public void reset() {
        this.currentDirection = Direction.RIGHT;
        this.length = INITIAL_LENGTH;
        
        // Reset body positions
        int startX = 10;
        int startY = 10;
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = startX - i;
            body[i][1] = startY;
        }
    }
    
    /**
     * Gets the head position of the snake.
     * 
     * @return an array containing x and y coordinates of the head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     * 
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((direction == Direction.UP && currentDirection != Direction.DOWN) ||
            (direction == Direction.DOWN && currentDirection != Direction.UP) ||
            (direction == Direction.LEFT && currentDirection != Direction.RIGHT) ||
            (direction == Direction.RIGHT && currentDirection != Direction.LEFT)) {
            currentDirection = direction;
        }
    }
}