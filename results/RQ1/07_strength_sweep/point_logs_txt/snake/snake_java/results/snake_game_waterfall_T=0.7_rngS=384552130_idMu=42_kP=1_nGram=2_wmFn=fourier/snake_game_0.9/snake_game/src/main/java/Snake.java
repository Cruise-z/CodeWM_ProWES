/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The head of the snake */
    private Position head;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** Default constructor initializes the snake at the center of the map */
    public Snake() {
        this.head = new Position(10, 10);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Initializes the snake with its starting position.
     */
    public void initialize() {
        // Reset snake to initial state
        this.head = new Position(10, 10);
        this.body.clear();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     */
    public void move() {
        // Save current head position as new body segment
        body.add(new Position(head.getX(), head.getY()));
        
        // Move head according to direction
        switch (direction) {
            case UP:
                head = new Position(head.getX(), head.getY() - 1);
                break;
            case DOWN:
                head = new Position(head.getX(), head.getY() + 1);
                break;
            case LEFT:
                head = new Position(head.getX() - 1, head.getY());
                break;
            case RIGHT:
                head = new Position(head.getX() + 1, head.getY());
                break;
        }
        
        // Remove tail segment if body size exceeds snake length
        if (body.size() > 0) {
            body.remove(0);
        }
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Add a new segment at the tail position
        if (body.size() > 0) {
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.getX(), tail.getY()));
        } else {
            // If no body segments, add segment behind head
            Position newSegment = new Position(head.getX(), head.getY());
            body.add(newSegment);
        }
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
     * @return the list of body segments
     */
    public java.util.List<Position> getBody() {
        return body;
    }
    
    /**
     * Changes the direction of the snake.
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
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}