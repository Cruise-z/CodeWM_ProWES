/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position headPosition;
    
    /** The list of positions representing the snake's body */
    private java.util.List<Position> body;
    
    /** The direction in which the snake is moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The initial position of the snake */
    private static final Position INITIAL_POSITION = new Position(10, 10);
    
    /** The initial direction of the snake */
    private static final Direction INITIAL_DIRECTION = Direction.RIGHT;

    /**
     * Default constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        reset();
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Calculate new head position based on current direction
        Position newHead = new Position(headPosition.x, headPosition.y);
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
        
        // Add new head position to the beginning of the body
        body.add(0, newHead);
        
        // Remove the last segment (tail) to maintain snake length
        body.remove(body.size() - 1);
        
        // Update head position
        headPosition = newHead;
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Add a new segment at the end of the body
        Position tail = body.get(body.size() - 1);
        body.add(new Position(tail.x, tail.y));
    }
    
    /**
     * Resets the snake to its initial state.
     * This includes resetting position, direction, and body.
     */
    public void reset() {
        // Initialize head position
        headPosition = new Position(INITIAL_POSITION.x, INITIAL_POSITION.y);
        
        // Initialize body segments
        body = new java.util.ArrayList<>();
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(headPosition.x - i, headPosition.y));
        }
        
        // Set initial direction
        direction = INITIAL_DIRECTION;
    }
    
    /**
     * Gets the current position of the snake's head.
     *
     * @return The head position of the snake
     */
    public Position getHeadPosition() {
        return headPosition;
    }
    
    /**
     * Sets the direction of the snake.
     * Prevents the snake from reversing into itself.
     *
     * @param direction The new direction for the snake
     */
    public void setDirection(Direction direction) {
        // Prevent reversing into itself
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = direction;
        }
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        // Check if head collides with any body segment
        for (int i = 1; i < body.size(); i++) {
            if (headPosition.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }
}