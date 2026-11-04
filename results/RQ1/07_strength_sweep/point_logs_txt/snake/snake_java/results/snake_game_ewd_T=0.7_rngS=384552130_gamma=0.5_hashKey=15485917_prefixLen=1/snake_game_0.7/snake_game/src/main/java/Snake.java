/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The body segments of the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The initial size of the snake */
    private static final int INITIAL_SIZE = 3;
    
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
     * Initializes the snake body with the initial size and position.
     */
    private void initializeBody() {
        // Clear existing body segments
        body.clear();
        
        // Add initial head position
        body.add(new java.awt.Point(INITIAL_HEAD_POSITION));
        
        // Add initial body segments
        for (int i = 1; i < INITIAL_SIZE; i++) {
            body.add(new java.awt.Point(INITIAL_HEAD_POSITION.x - i, INITIAL_HEAD_POSITION.y));
        }
    }

    /**
     * Moves the snake in its current direction.
     * Updates the position of each body segment to follow the head.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the current head position
        java.awt.Point head = body.get(0);
        java.awt.Point newHead = new java.awt.Point(head);
        
        // Move head according to direction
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
        
        // Shift all body segments
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, body.get(i - 1));
        }
        
        // Set new head position
        body.set(0, newHead);
    }

    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the last segment (tail)
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(new java.awt.Point(tail));
    }

    /**
     * Resets the snake to its initial state.
     * Clears the body and reinitializes it.
     */
    public void reset() {
        direction = Direction.RIGHT;
        initializeBody();
    }

    /**
     * Gets the head position of the snake.
     *
     * @return the head position as a Point
     */
    public java.awt.Point getHead() {
        if (body.isEmpty()) {
            return null;
        }
        return body.get(0);
    }

    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Sets the direction of the snake.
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
     * Gets the body segments of the snake.
     *
     * @return the list of body segments
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
}