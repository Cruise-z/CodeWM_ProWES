/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The list of body segments representing the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The initial position of the snake's head */
    private static final java.awt.Point INITIAL_HEAD_POSITION = new java.awt.Point(10, 10);
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        initializeBody();
    }
    
    /**
     * Initializes the snake body with the default length and position.
     */
    private void initializeBody() {
        body.clear();
        java.awt.Point head = new java.awt.Point(INITIAL_HEAD_POSITION);
        
        // Create the initial body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new java.awt.Point(head.x - i, head.y));
        }
    }
    
    /**
     * Moves the snake in its current direction.
     * The head moves forward and the tail segment is removed.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = body.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head);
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
        
        // Add new head position to the front
        body.add(0, newHead);
        
        // Remove the last segment (tail)
        body.remove(body.size() - 1);
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the position of the last segment (tail)
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(new java.awt.Point(tail));
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't reverse directly).
     *
     * @param newDirection The new direction to set
     */
    public void setDirection(Direction newDirection) {
        // Prevent 180-degree turns
        if ((newDirection == Direction.UP && direction != Direction.DOWN) ||
            (newDirection == Direction.DOWN && direction != Direction.UP) ||
            (newDirection == Direction.LEFT && direction != Direction.RIGHT) ||
            (newDirection == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = newDirection;
        }
    }
    
    /**
     * Gets the current head position of the snake.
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
     * Clears the body and reinitializes with default values.
     */
    public void reset() {
        initializeBody();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Gets the current body segments of the snake.
     *
     * @return A list of Points representing the snake body
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
}