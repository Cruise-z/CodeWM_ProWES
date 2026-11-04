/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and collision detection.
 */
public class Snake {
    /** The position of the snake's head */
    private Position headPosition;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The current direction of the snake's movement */
    private Direction direction;
    
    /** The default size of the snake */
    private static final int DEFAULT_SIZE = 3;
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake with a default size and position.
     */
    public Snake() {
        this.headPosition = new Position(10, 10);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize the body segments
        for (int i = 0; i < DEFAULT_SIZE; i++) {
            body.add(new Position(10 - i, 10));
        }
    }
    
    /**
     * Moves the snake in its current direction.
     * Updates the head position and shifts the body segments accordingly.
     */
    public void move() {
        // Calculate new head position based on direction
        Position newHead = new Position(headPosition.x, headPosition.y);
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
        
        // Shift body segments
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, body.get(i - 1));
        }
        
        // Update head position
        body.set(0, headPosition);
        headPosition = newHead;
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Add a new segment at the tail position
        Position tail = body.get(body.size() - 1);
        body.add(new Position(tail.x, tail.y));
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake collides with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        // Check if head collides with any body segment
        for (int i = 1; i < body.size(); i++) {
            if (headPosition.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return the head position
     */
    public Position getHeadPosition() {
        return headPosition;
    }
    
    /**
     * Sets the direction of the snake's movement.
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
}