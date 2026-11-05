/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and collision detection.
 */
public class Snake {
    /** The body segments of the snake */
    private java.util.List<java.awt.Point> body;
    
    /** The current direction of the snake's movement */
    private Direction direction;
    
    /** The next direction to change to */
    private Direction nextDirection;
    
    /** The initial size of the snake */
    private static final int INITIAL_SIZE = 3;
    
    /** The initial position of the snake's head */
    private static final java.awt.Point INITIAL_HEAD_POSITION = new java.awt.Point(10, 10);

    /**
     * Constructor for Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        initialize();
    }
    
    /**
     * Initializes the snake with its initial body segments.
     */
    public void initialize() {
        body.clear();
        java.awt.Point head = new java.awt.Point(INITIAL_HEAD_POSITION);
        body.add(head);
        
        // Add initial body segments
        for (int i = 1; i < INITIAL_SIZE; i++) {
            body.add(new java.awt.Point(head.x - i, head.y));
        }
    }
    
    /**
     * Moves the snake in its current direction.
     * Updates the position of each segment based on the previous segment's position.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Get current head position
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
        
        // Add new head position
        body.add(0, newHead);
        
        // Remove tail segment (unless growing)
        body.remove(body.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Get the position of the last segment
        java.awt.Point tail = body.get(body.size() - 1);
        // Add a new segment at the same position as the tail
        body.add(new java.awt.Point(tail));
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        java.awt.Point head = getHead();
        // Check if head collides with any body segment except the head itself
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return Point representing the head position
     */
    public java.awt.Point getHead() {
        return body.get(0);
    }
    
    /**
     * Gets the entire body of the snake.
     *
     * @return List of Points representing the snake body
     */
    public java.util.List<java.awt.Point> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Sets the direction for the snake to move next.
     * Prevents 180-degree turns.
     *
     * @param direction the new direction
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.nextDirection = direction;
        }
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