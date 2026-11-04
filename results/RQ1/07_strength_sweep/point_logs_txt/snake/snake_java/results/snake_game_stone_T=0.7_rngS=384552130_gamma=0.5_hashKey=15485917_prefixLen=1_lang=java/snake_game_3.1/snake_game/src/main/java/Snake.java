/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The head of the snake */
    private Position head;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The current direction of the snake's movement */
    private Direction direction;
    
    /** The default starting position of the snake */
    private static final Position DEFAULT_HEAD = new Position(10, 10);
    
    /** The default starting direction of the snake */
    private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

    /**
     * Constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.head = DEFAULT_HEAD;
        this.body = new java.util.ArrayList<>();
        this.direction = DEFAULT_DIRECTION;
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the head position and shifts body segments accordingly.
     */
    public void move() {
        // Save current head position as previous head
        Position previousHead = new Position(head.x, head.y);
        
        // Move head according to direction
        switch (direction) {
            case UP:
                head.y--;
                break;
            case DOWN:
                head.y++;
                break;
            case LEFT:
                head.x--;
                break;
            case RIGHT:
                head.x++;
                break;
        }
        
        // Shift body segments
        if (!body.isEmpty()) {
            // Move the last segment to previous head position
            body.add(0, previousHead);
            // Remove the last segment
            body.remove(body.size() - 1);
        }
    }

    /**
     * Makes the snake grow by adding a new segment at the tail.
     * The new segment is added at the current tail position.
     */
    public void grow() {
        // If body is empty, add segment after head
        if (body.isEmpty()) {
            body.add(new Position(head.x, head.y));
        } else {
            // Add segment at the end of the body
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.x, tail.y));
        }
    }

    /**
     * Resets the snake to its initial state.
     * Clears the body and resets head position and direction.
     */
    public void reset() {
        this.head = DEFAULT_HEAD;
        this.body.clear();
        this.direction = DEFAULT_DIRECTION;
    }

    /**
     * Gets the current head position of the snake.
     *
     * @return the head position
     */
    public Position getHead() {
        return head;
    }

    /**
     * Gets the current body segments of the snake.
     *
     * @return the body segments
     */
    public java.util.List<Position> getBody() {
        return body;
    }

    /**
     * Sets the direction of the snake's movement.
     *
     * @param direction the new direction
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
        return direction;
    }
}