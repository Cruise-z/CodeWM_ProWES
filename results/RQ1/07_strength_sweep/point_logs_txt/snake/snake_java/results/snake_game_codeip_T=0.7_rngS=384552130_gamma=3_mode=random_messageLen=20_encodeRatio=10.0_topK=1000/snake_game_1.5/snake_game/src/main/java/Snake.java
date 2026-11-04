/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and head position tracking.
 */
public class Snake {
    // Default snake initial length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as coordinates
    private int[][] body;
    
    // Current direction of the snake movement
    private Direction direction;
    
    // Initial position of the snake
    private int[] initialPosition;
    
    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new int[INITIAL_LENGTH][2];
        this.direction = Direction.RIGHT;
        this.initialPosition = new int[]{10, 10};
        
        // Initialize snake body at initial position
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = initialPosition[0] - i;
            body[i][1] = initialPosition[1];
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the body positions accordingly.
     */
    public void move() {
        // Store the current head position
        int[] newHead = {body[0][0], body[0][1]};
        
        // Calculate new head position based on direction
        switch (direction) {
            case UP:
                newHead[1]--;
                break;
            case DOWN:
                newHead[1]++;
                break;
            case LEFT:
                newHead[0]--;
                break;
            case RIGHT:
                newHead[0]++;
                break;
        }
        
        // Shift all body segments one position forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Set new head position
        body[0][0] = newHead[0];
        body[0][1] = newHead[1];
    }
    
    /**
     * Increases the size of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with one additional element
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail (last segment)
        newBody[body.length][0] = body[body.length - 1][0];
        newBody[body.length][1] = body[body.length - 1][1];
        
        // Replace old body with new one
        body = newBody;
    }
    
    /**
     * Resets the snake to its initial state.
     * Clears the body and resets to initial position and direction.
     */
    public void reset() {
        // Reinitialize snake body
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = initialPosition[0] - i;
            body[i][1] = initialPosition[1];
        }
        
        // Reset direction
        direction = Direction.RIGHT;
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return an array containing [x, y] coordinates of the snake's head
     */
    public int[] getHead() {
        return new int[]{body[0][0], body[0][1]};
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return the current Direction enum value
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Sets the direction of the snake.
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return a 2D array containing all body segment coordinates
     */
    public int[][] getBody() {
        return body;
    }
}