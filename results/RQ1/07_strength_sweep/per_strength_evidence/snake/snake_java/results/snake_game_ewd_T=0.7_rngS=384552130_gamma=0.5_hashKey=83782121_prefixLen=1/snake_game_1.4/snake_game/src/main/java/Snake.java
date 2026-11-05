/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial position of the snake head
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body segments (represented as coordinates)
    private java.util.List<int[]> body;
    
    // Direction of snake movement
    private Direction direction;
    
    /**
     * Constructor initializes the snake with a default position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake body with one segment at the starting position
        body.add(new int[]{INITIAL_X, INITIAL_Y});
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the tail follows.
     */
    public void move() {
        // Get the current head position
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
        
        // Add new head position to the beginning of the body list
        body.add(0, newHead);
        
        // Remove the tail segment (last element) to simulate movement
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the current tail position
        int[] tail = body.get(body.size() - 1);
        
        // Create a new segment at the same position as the tail
        body.add(new int[]{tail[0], tail[1]});
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return array containing x and y coordinates of the snake's head
     */
    public int[] getHead() {
        return body.get(0);
    }
    
    /**
     * Sets the direction of the snake movement.
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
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
     * Gets the entire body of the snake.
     *
     * @return list of body segments represented as coordinate arrays
     */
    public java.util.List<int[]> getBody() {
        return this.body;
    }
    
    /**
     * Enum representing possible directions of snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}