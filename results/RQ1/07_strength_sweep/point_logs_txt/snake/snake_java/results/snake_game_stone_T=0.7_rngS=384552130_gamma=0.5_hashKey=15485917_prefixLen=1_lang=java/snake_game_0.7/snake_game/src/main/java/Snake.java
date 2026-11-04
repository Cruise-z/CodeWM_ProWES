/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of body parts of the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The direction the snake will move next */
    private Direction nextDirection;
    
    /** Default snake length */
    private static final int INITIAL_LENGTH = 3;
    
    /** Default starting position */
    private static final java.awt.Point INITIAL_POSITION = new java.awt.Point(10, 10);

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default body and direction.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        
        // Initialize the snake body with default length
        initializeBody();
    }

    /**
     * Initializes the snake body with default positions.
     */
    private void initializeBody() {
        // Clear existing body
        body.clear();
        
        // Add body parts in a straight line
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new java.awt.Point(INITIAL_POSITION.x - i, INITIAL_POSITION.y));
        }
    }

    /**
     * Moves the snake in its current direction.
     * Updates the position of each body part.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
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
        
        // Shift all body parts one position forward
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, body.get(i - 1));
        }
        
        // Set the new head position
        body.set(0, newHead);
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the last segment (tail)
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the same position as the tail
        body.add(new java.awt.Point(tail.x, tail.y));
    }

    /**
     * Gets the head of the snake.
     *
     * @return the head position as a Point
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }

    /**
     * Gets the entire body of the snake.
     *
     * @return a copy of the body list
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns.
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction == Direction.UP) ||
            (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
            return;
        }
        
        this.nextDirection = direction;
    }

    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}