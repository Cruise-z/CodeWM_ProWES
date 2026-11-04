/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The body segments of the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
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
     * Constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        reset();
    }
    
    /**
     * Resets the snake to its initial state.
     * Sets the snake's body to the initial length and position.
     */
    public void reset() {
        body.clear();
        java.awt.Point startPosition = new java.awt.Point(DEFAULT_START_POSITION.x, DEFAULT_START_POSITION.y);
        
        // Create initial body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new java.awt.Point(startPosition.x - i, startPosition.y));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = body.get(0);
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        
        // Calculate new head position based on direction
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
        
        // Add new head position
        body.add(0, newHead);
        
        // Remove the tail segment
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
        
        // Add a new segment at the tail position
        body.add(new java.awt.Point(tail.x, tail.y));
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param newDirection The new direction to set
     */
    public void changeDirection(Direction newDirection) {
        // Prevent 180-degree turns
        if ((newDirection == Direction.UP && direction != Direction.DOWN) ||
            (newDirection == Direction.DOWN && direction != Direction.UP) ||
            (newDirection == Direction.LEFT && direction != Direction.RIGHT) ||
            (newDirection == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = newDirection;
        }
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return The head position as a Point
     */
    public java.awt.Point getHead() {
        if (body.isEmpty()) {
            return null;
        }
        return body.get(0);
    }
    
    /**
     * Gets the current body segments of the snake.
     *
     * @return A copy of the body segments list
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return The current direction
     */
    public Direction getDirection() {
        return direction;
    }
}