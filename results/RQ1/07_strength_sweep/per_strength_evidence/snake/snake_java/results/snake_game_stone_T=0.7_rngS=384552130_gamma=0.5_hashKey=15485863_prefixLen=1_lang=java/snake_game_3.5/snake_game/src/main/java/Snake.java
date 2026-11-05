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
        // Initialize the snake body with default positions
        this.body = new int[INITIAL_LENGTH][2];
        this.direction = Direction.RIGHT;
        
        // Set initial positions for the snake (example starting position)
        // The head is at position [0, 0], then body segments follow
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = 0;  // X coordinate
            body[i][1] = 0;  // Y coordinate
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Calculate new head position based on current direction
        int newHeadX = body[0][0];
        int newHeadY = body[0][1];
        
        switch (direction) {
            case UP:
                newHeadY--;
                break;
            case DOWN:
                newHeadY++;
                break;
            case LEFT:
                newHeadX--;
                break;
            case RIGHT:
                newHeadX++;
                break;
        }
        
        // Shift all body segments one position forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Update the head position
        body[0][0] = newHeadX;
        body[0][1] = newHeadY;
    }
    
    /**
     * Increases the size of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with increased size
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the end (tail position)
        // The new segment will be at the same position as the old tail
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace the old body with the new one
        body = newBody;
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
     * Prevents 180-degree turns (e.g., from RIGHT to LEFT).
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Avoid 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = direction;
        }
    }
    
    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}