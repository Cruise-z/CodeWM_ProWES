/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The body parts of the snake represented as coordinates */
    private java.util.List<java.awt.Point> body;
    
    /** The current direction of the snake's movement */
    private Direction direction;
    
    /** The default size of the snake */
    private static final int INITIAL_SIZE = 3;
    
    /** The default starting position of the snake */
    private static final java.awt.Point INITIAL_POSITION = new java.awt.Point(10, 10);
    
    /** Enum representing possible directions for snake movement */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Constructor for the Snake class.
     * Initializes the snake with default size and position.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        initializeBody();
    }
    
    /**
     * Initializes the snake body with default size and position.
     */
    private void initializeBody() {
        // Clear existing body parts
        body.clear();
        
        // Add initial body parts (head and tail)
        for (int i = 0; i < INITIAL_SIZE; i++) {
            body.add(new java.awt.Point(INITIAL_POSITION.x - i, INITIAL_POSITION.y));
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
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
        switch (direction) {
            case UP:
                newHead.translate(0, -1);
                break;
            case DOWN:
                newHead.translate(0, 1);
                break;
            case LEFT:
                newHead.translate(-1, 0);
                break;
            case RIGHT:
                newHead.translate(1, 0);
                break;
        }
        
        // Add new head position to the front of the body
        body.add(0, newHead);
        
        // Remove the last segment (tail) to simulate movement
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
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
     * Resets the snake to its initial state.
     * Clears the body and reinitializes it.
     */
    public void reset() {
        initializeBody();
        this.direction = Direction.RIGHT;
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
     * Gets the current body segments of the snake.
     *
     * @return A list of Point objects representing the snake's body
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
}