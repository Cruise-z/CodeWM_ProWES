/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of body parts of the snake */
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
     * Constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        initializeBody();
    }

    /**
     * Initializes the snake body with the initial length and position.
     */
    private void initializeBody() {
        // Clear existing body parts
        body.clear();
        
        // Add the head
        body.add(new java.awt.Point(INITIAL_HEAD_POSITION));
        
        // Add the rest of the body segments
        for (int i = 1; i < INITIAL_LENGTH; i++) {
            body.add(new java.awt.Point(INITIAL_HEAD_POSITION.x - i, INITIAL_HEAD_POSITION.y));
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Get the current head position
        java.awt.Point head = body.get(0);
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head);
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
        
        // Add the new head position to the beginning of the body
        body.add(0, newHead);
        
        // Remove the last segment (tail) to simulate movement
        body.remove(body.size() - 1);
    }

    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Get the position of the tail
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(new java.awt.Point(tail));
    }

    /**
     * Resets the snake to its initial state.
     * This includes resetting its position, direction, and body.
     */
    public void reset() {
        this.direction = Direction.RIGHT;
        initializeBody();
    }

    /**
     * Gets the head of the snake.
     *
     * @return the head position as a Point object
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }

    /**
     * Gets the entire body of the snake.
     *
     * @return a copy of the body as a List of Points
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction the new direction to set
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
}