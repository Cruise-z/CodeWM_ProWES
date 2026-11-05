/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial length of the snake
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as an array of coordinates
    private int[][] body;
    
    // Current direction of the snake movement
    private Direction direction;
    
    // Constructor initializes the snake with default values
    public Snake() {
        // Initialize body with default size
        this.body = new int[INITIAL_LENGTH][2];
        
        // Initialize direction to right
        this.direction = Direction.RIGHT;
        
        // Initialize snake at the center of the map
        // Assuming map is large enough for initial positioning
        int startX = 10;
        int startY = 10;
        
        // Initialize each segment of the snake
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = startX - i;  // X coordinate decreases for initial horizontal snake
            body[i][1] = startY;      // Y coordinate remains same
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Get current head position
        int headX = body[0][0];
        int headY = body[0][1];
        
        // Calculate new head position based on direction
        switch (direction) {
            case UP:
                headY--;
                break;
            case DOWN:
                headY++;
                break;
            case LEFT:
                headX--;
                break;
            case RIGHT:
                headX++;
                break;
        }
        
        // Shift all body segments one position forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Set new head position
        body[0][0] = headX;
        body[0][1] = headY;
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * The tail segment is duplicated to extend the snake.
     */
    public void grow() {
        // Create a new body array with one additional segment
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new tail segment (duplicate last segment)
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace old body with new one
        this.body = newBody;
    }
    
    /**
     * Gets the head position of the snake.
     * 
     * @return array containing [x, y] coordinates of the snake's head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from up to down).
     * 
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = direction;
        }
    }
    
    /**
     * Gets the current direction of the snake.
     * 
     * @return the current direction
     */
    public Direction getDirection() {
        return this.direction;
    }
    
    /**
     * Gets all body segments of the snake.
     * 
     * @return array of body segments where each segment is [x, y]
     */
    public int[][] getBody() {
        return this.body.clone();
    }
    
    /**
     * Enum representing possible directions of snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}