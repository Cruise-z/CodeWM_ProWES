/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    /** The list of body parts of the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The direction in which the snake is moving */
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
     * Initializes the snake with a default size and position.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize the snake body with default size
        for (int i = 0; i < INITIAL_SIZE; i++) {
            body.add(new java.awt.Point(INITIAL_HEAD_POSITION.x - i, INITIAL_HEAD_POSITION.y));
        }
    }
    
    /**
     * Moves the snake in its current direction.
     * The snake's head moves one step in the current direction,
     * and the rest of the body follows.
     */
    public void move() {
        // Get the current head position
        java.awt.Point head = body.get(0);
        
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
        
        // Add new head position at the beginning of the body list
        body.add(0, newHead);
        
        // Remove the tail (last element) to maintain snake length
        body.remove(body.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Get the current tail position
        java.awt.Point tail = body.get(body.size() - 1);
        
        // Add a new segment at the tail position
        body.add(tail);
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
     * @return the list of body segments
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from UP to DOWN).
     *
     * @param direction the new direction for the snake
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