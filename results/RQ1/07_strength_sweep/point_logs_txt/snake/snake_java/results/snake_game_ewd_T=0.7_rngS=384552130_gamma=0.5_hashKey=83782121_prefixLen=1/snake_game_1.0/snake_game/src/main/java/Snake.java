/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    // Default snake initial position (head at center of map)
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body parts (represented as coordinates)
    private java.util.List<int[]> body;
    
    // Direction of snake movement (default right)
    private Direction direction;
    
    /**
     * Constructor initializes the snake with default position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake body with one segment (the head)
        body.add(new int[]{INITIAL_X, INITIAL_Y});
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Get current head position
        int[] head = body.get(0);
        int[] newHead = new int[2];
        
        // Calculate new head position based on direction
        switch (direction) {
            case UP:
                newHead[0] = head[0];
                newHead[1] = head[1] - 1;
                break;
            case DOWN:
                newHead[0] = head[0];
                newHead[1] = head[1] + 1;
                break;
            case LEFT:
                newHead[0] = head[0] - 1;
                newHead[1] = head[1];
                break;
            case RIGHT:
                newHead[0] = head[0] + 1;
                newHead[1] = head[1];
                break;
        }
        
        // Add new head position to beginning of body
        body.add(0, newHead);
        
        // Remove the tail (last element) to simulate movement
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the tail position
        int[] tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(new int[]{tail[0], tail[1]});
    }
    
    /**
     * Gets the head of the snake.
     *
     * @return array containing x and y coordinates of the snake's head
     */
    public int[] getHead() {
        return body.get(0);
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't go directly opposite).
     *
     * @param direction new direction to set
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
     * @return current direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets the full body of the snake.
     *
     * @return list of coordinate arrays representing each segment of the snake
     */
    public java.util.List<int[]> getBody() {
        return new java.util.ArrayList<>(body);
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