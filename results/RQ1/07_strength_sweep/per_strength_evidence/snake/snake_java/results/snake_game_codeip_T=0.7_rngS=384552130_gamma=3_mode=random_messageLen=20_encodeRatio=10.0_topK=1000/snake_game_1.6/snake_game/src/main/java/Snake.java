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
     * Updates the position of each segment based on the previous segment's position.
     */
    public void move() {
        // Save the tail position before moving
        int[] tail = {body[body.length - 1][0], body[body.length - 1][1]};
        
        // Move each segment to the position of the previous segment
        for (int i = body.length - 1; i > 0; i--) {
            body[i][0] = body[i - 1][0];
            body[i][1] = body[i - 1][1];
        }
        
        // Move the head based on current direction
        switch (direction) {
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
     * Grows the snake by adding a new segment at the tail position.
     */
    public void grow() {
        // Create a new array with one additional element
        int[][] newBody = new int[body.length + 1][2];
        
        // Copy existing body segments
        for (int i = 0; i < body.length; i++) {
            newBody[i][0] = body[i][0];
            newBody[i][1] = body[i][1];
        }
        
        // Add new segment at the tail position
        newBody[newBody.length - 1][0] = body[body.length - 1][0];
        newBody[newBody.length - 1][1] = body[body.length - 1][1];
        
        // Replace the old body with the new one
        body = newBody;
    }

    /**
     * Resets the snake to its initial state.
     * Reinitializes the snake at the starting position with default length.
     */
    public void reset() {
        this.direction = Direction.RIGHT;
        this.body = new int[INITIAL_LENGTH][2];
        
        // Initialize snake body at initial position
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i][0] = initialPosition[0] - i;
            body[i][1] = initialPosition[1];
        }
    }

    /**
     * Gets the head position of the snake.
     *
     * @return an array containing x and y coordinates of the snake head
     */
    public int[] getHeadPosition() {
        return new int[]{body[0][0], body[0][1]};
    }

    /**
     * Changes the direction of the snake movement.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turn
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
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}