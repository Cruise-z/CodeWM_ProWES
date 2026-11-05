/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of body parts of the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The current direction of the snake's movement */
    private Direction direction;
    
    /** The previous direction of the snake's movement */
    private Direction previousDirection;
    
    /** The size of the snake's body */
    private static final int INITIAL_SIZE = 3;
    
    /** The default starting position of the snake */
    private static final java.awt.Point INITIAL_POSITION = new java.awt.Point(10, 10);

    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default size and position.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.previousDirection = Direction.RIGHT;
        initializeBody();
    }

    /**
     * Initializes the snake's body with the initial size and position.
     */
    private void initializeBody() {
        // Clear any existing body parts
        body.clear();
        
        // Add initial body parts
        for (int i = 0; i < INITIAL_SIZE; i++) {
            body.add(new java.awt.Point(INITIAL_POSITION.x - i, INITIAL_POSITION.y));
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the positions of all body parts accordingly.
     */
    public void move() {
        // Store the current direction for potential validation
        previousDirection = direction;
        
        // Get the current head position
        java.awt.Point head = getHead();
        
        // Calculate new head position based on direction
        java.awt.Point newHead = new java.awt.Point(head.x, head.y);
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
        
        // Shift all body parts to the next position
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, new java.awt.Point(body.get(i - 1).x, body.get(i - 1).y));
        }
        
        // Set the new head position
        body.set(0, newHead);
    }

    /**
     * Makes the snake grow by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Get the tail position
        java.awt.Point tail = getTail();
        
        // Add a new segment at the tail position
        body.add(new java.awt.Point(tail.x, tail.y));
    }

    /**
     * Gets the current head position of the snake.
     *
     * @return the head position as a Point object
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }

    /**
     * Gets the current tail position of the snake.
     *
     * @return the tail position as a Point object
     */
    public java.awt.Point getTail() {
        return body.get(body.size() - 1);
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
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction the new direction to set
     * @throws IllegalArgumentException if an invalid direction is provided
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction == Direction.UP) ||
            (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
            return;
        }
        
        this.direction = direction;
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
     * Resets the snake to its initial state.
     * This includes resetting its position, size, and direction.
     */
    public void reset() {
        initializeBody();
        direction = Direction.RIGHT;
        previousDirection = Direction.RIGHT;
    }
}