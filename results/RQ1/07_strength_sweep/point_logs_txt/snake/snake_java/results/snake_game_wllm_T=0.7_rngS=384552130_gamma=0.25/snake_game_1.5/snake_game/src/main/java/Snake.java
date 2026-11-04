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
    
    /** The default starting position for the snake */
    private static final Position DEFAULT_START_POSITION = new Position(10, 10);
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.head = DEFAULT_START_POSITION;
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize the body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(head.getX() - i, head.getY()));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the head position and shifts the body segments.
     */
    public void move() {
        // Calculate new head position based on current direction
        Position newHead = new Position(head.getX(), head.getY());
        switch (direction) {
            case UP:
                newHead.setY(head.getY() - 1);
                break;
            case DOWN:
                newHead.setY(head.getY() + 1);
                break;
            case LEFT:
                newHead.setX(head.getX() - 1);
                break;
            case RIGHT:
                newHead.setX(head.getX() + 1);
                break;
        }
        
        // Shift body segments
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, body.get(i - 1));
        }
        
        // Update head position
        body.set(0, head);
        head = newHead;
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Add a new segment at the tail position
        Position tail = body.get(body.size() - 1);
        body.add(tail);
    }
    
    /**
     * Resets the snake to its initial state.
     * Clears the body and resets position and direction.
     */
    public void reset() {
        this.head = DEFAULT_START_POSITION;
        this.body.clear();
        
        // Reinitialize the body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(head.getX() - i, head.getY()));
        }
        
        this.direction = Direction.RIGHT;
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
     * Sets the direction the snake should move next.
     *
     * @param direction the new direction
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
     * Checks if the snake has collided with itself.
     * Collision occurs when the head touches any body segment.
     *
     * @return true if collision occurred, false otherwise
     */
    public boolean checkSelfCollision() {
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }
}