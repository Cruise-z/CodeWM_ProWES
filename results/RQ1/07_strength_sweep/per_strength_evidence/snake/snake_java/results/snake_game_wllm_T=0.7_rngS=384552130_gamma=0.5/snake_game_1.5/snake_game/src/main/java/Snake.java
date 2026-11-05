/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The body parts of the snake represented as coordinates */
    private java.util.List<java.awt.Point> body;
    
    /** The direction in which the snake is moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The default starting position of the snake */
    private static final java.awt.Point DEFAULT_START_POSITION = new java.awt.Point(10, 10);
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Resets the snake to its initial state at the specified position.
     *
     * @param map The game map to determine valid positions
     */
    public void reset(Map map) {
        body.clear();
        
        // Initialize snake at default position
        java.awt.Point startPosition = new java.awt.Point(DEFAULT_START_POSITION.x, DEFAULT_START_POSITION.y);
        
        // Add initial body parts
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new java.awt.Point(startPosition.x - i, startPosition.y));
        }
        
        // Set initial direction
        direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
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
        
        // Add new head position to the front
        body.add(0, newHead);
        
        // Remove the tail (last element)
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the tail
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return The head position as a Point object
     */
    public java.awt.Point getHead() {
        if (body.isEmpty()) {
            return null;
        }
        return body.get(0);
    }
    
    /**
     * Sets the direction of the snake movement.
     *
     * @param direction The new direction for the snake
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
     * @return The current direction
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return A list of points representing the snake's body
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
}