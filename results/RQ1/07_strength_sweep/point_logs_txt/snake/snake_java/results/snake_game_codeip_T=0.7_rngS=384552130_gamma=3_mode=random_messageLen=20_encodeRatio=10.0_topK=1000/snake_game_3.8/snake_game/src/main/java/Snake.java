/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position head;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The initial position of the snake */
    private static final Position INITIAL_POSITION = new Position(10, 10);
    
    /** The initial direction of the snake */
    private static final Direction INITIAL_DIRECTION = Direction.RIGHT;

    /**
     * Constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.head = INITIAL_POSITION;
        this.body = new java.util.ArrayList<>();
        this.direction = INITIAL_DIRECTION;
        initializeBody();
    }
    
    /**
     * Initializes the snake body with the initial length.
     */
    private void initializeBody() {
        // Clear existing body segments
        body.clear();
        
        // Add the head as the first segment
        body.add(new Position(head.x, head.y));
        
        // Add the rest of the body segments
        for (int i = 1; i < INITIAL_LENGTH; i++) {
            switch (direction) {
                case RIGHT:
                    body.add(new Position(head.x - i, head.y));
                    break;
                case LEFT:
                    body.add(new Position(head.x + i, head.y));
                    break;
                case UP:
                    body.add(new Position(head.x, head.y + i));
                    break;
                case DOWN:
                    body.add(new Position(head.x, head.y - i));
                    break;
            }
        }
    }
    
    /**
     * Moves the snake in its current direction.
     * Updates the head position and shifts the body segments.
     */
    public void move() {
        // Save the current head position for body movement
        Position oldHead = new Position(head.x, head.y);
        
        // Move head according to direction
        switch (direction) {
            case RIGHT:
                head.x++;
                break;
            case LEFT:
                head.x--;
                break;
            case UP:
                head.y--;
                break;
            case DOWN:
                head.y++;
                break;
        }
        
        // Shift body segments
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, new Position(body.get(i - 1).x, body.get(i - 1).y));
        }
        
        // Update the first body segment to the previous head position
        if (!body.isEmpty()) {
            body.set(0, oldHead);
        }
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Get the last segment (tail) position
        Position tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(new Position(tail.x, tail.y));
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        this.head = INITIAL_POSITION;
        this.direction = INITIAL_DIRECTION;
        initializeBody();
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
     * @return the list of body positions
     */
    public java.util.List<Position> getBody() {
        return body;
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't reverse direction).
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
}