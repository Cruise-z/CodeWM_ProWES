/**
 * Snake represents the player's snake in the game.
 * It handles the snake's movement, growth, and position tracking.
 */
public class Snake {
    // Default snake initial position (x, y)
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body segments (head is at index 0)
    private java.util.List<java.awt.Point> body;
    
    // Current direction of snake movement
    private Direction direction;
    
    /**
     * Constructs a new Snake instance with default initial position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.body.add(new java.awt.Point(INITIAL_X, INITIAL_Y));
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the tail segment is removed.
     */
    public void move() {
        // Get current head position
        java.awt.Point head = body.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.y--;
                break;
            case DOWN:
                newHead.y++;
                break;
            case LEFT:
                newHead.x--;
                break;
            case RIGHT:
                newHead.x++;
                break;
        }
        
        // Add new head position to beginning of body
        body.add(0, newHead);
        
        // Remove the last segment (tail)
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at tail position
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return Point representing the head position
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }
    
    /**
     * Sets the direction of the snake movement.
     * Prevents 180-degree turns (can't reverse directly).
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
     * Gets the current direction of the snake.
     *
     * @return the current direction
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return list of points representing the snake body
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}