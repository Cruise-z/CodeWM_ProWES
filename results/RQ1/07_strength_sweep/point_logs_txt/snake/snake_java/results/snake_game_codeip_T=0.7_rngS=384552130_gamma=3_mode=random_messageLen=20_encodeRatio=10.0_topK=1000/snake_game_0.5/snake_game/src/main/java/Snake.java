/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default snake initial position (head at center)
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Snake body segments (head is at index 0)
    private java.util.List<java.awt.Point> body;
    
    // Direction of snake movement (default is right)
    private Direction direction;

    /**
     * Constructor initializes the snake with default position and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake with 3 segments
        this.body.add(new java.awt.Point(INITIAL_X, INITIAL_Y));
        this.body.add(new java.awt.Point(INITIAL_X - 1, INITIAL_Y));
        this.body.add(new java.awt.Point(INITIAL_X - 2, INITIAL_Y));
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Get current head position
        java.awt.Point head = body.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.y -= 1;
                break;
            case DOWN:
                newHead.y += 1;
                break;
            case LEFT:
                newHead.x -= 1;
                break;
            case RIGHT:
                newHead.x += 1;
                break;
        }
        
        // Add new head to beginning of body
        body.add(0, newHead);
        
        // Remove tail segment (last element)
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
     * Gets the head position of the snake.
     *
     * @return Point representing the head position
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }

    /**
     * Gets the current direction of the snake.
     *
     * @return Direction enum representing current direction
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Sets the direction of the snake.
     * Prevents 180-degree turns (can't reverse directly).
     *
     * @param direction New direction to set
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
     * Gets all segments of the snake.
     *
     * @return List of Points representing snake segments
     */
    public java.util.List<java.awt.Point> getBody() {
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