/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    // Default initial length of the snake
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body segments represented as an array of positions
    private Position[] body;
    
    // Current direction of the snake's movement
    private Direction direction;
    
    // Initial position of the snake (center of the map)
    private static final Position INITIAL_POSITION = new Position(10, 10);

    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        this.body = new Position[INITIAL_LENGTH];
        this.direction = Direction.RIGHT;
        
        // Initialize the snake body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body[i] = new Position(INITIAL_POSITION.getX() - i, INITIAL_POSITION.getY());
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Calculate new head position based on current direction
        Position newHead = calculateNewHeadPosition();
        
        // Shift all body segments to the right (move each segment to the position of the previous one)
        for (int i = body.length - 1; i > 0; i--) {
            body[i] = body[i - 1];
        }
        
        // Place the new head at the beginning of the body array
        body[0] = newHead;
    }

    /**
     * Calculates the new head position based on the current direction.
     *
     * @return Position of the new head after movement
     */
    private Position calculateNewHeadPosition() {
        Position currentHead = getHead();
        switch (direction) {
            case UP:
                return new Position(currentHead.getX(), currentHead.getY() - 1);
            case DOWN:
                return new Position(currentHead.getX(), currentHead.getY() + 1);
            case LEFT:
                return new Position(currentHead.getX() - 1, currentHead.getY());
            case RIGHT:
                return new Position(currentHead.getX() + 1, currentHead.getY());
            default:
                throw new IllegalStateException("Unexpected direction: " + direction);
        }
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     * The snake grows when it eats food.
     */
    public void grow() {
        // Create a new array with one additional slot
        Position[] newBody = new Position[body.length + 1];
        
        // Copy existing segments
        System.arraycopy(body, 0, newBody, 0, body.length);
        
        // Add the new tail segment at the end
        Position oldTail = body[body.length - 1];
        newBody[newBody.length - 1] = new Position(oldTail.getX(), oldTail.getY());
        
        // Update the body reference
        body = newBody;
    }

    /**
     * Gets the head position of the snake.
     *
     * @return Position of the snake's head
     */
    public Position getHead() {
        return body[0];
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from RIGHT to LEFT).
     *
     * @param direction New direction for the snake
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
     * @return Current direction of the snake
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Gets the full body of the snake.
     *
     * @return Array of positions representing the snake's body
     */
    public Position[] getBody() {
        return body.clone(); // Return a copy to prevent external modification
    }

    /**
     * Checks if the snake collides with itself.
     * Collision occurs when the head touches any body segment except the tail.
     *
     * @return true if collision with self occurs, false otherwise
     */
    public boolean collidesWithSelf() {
        Position head = getHead();
        // Skip checking against the tail since it's always moving away
        for (int i = 1; i < body.length; i++) {
            if (head.equals(body[i])) {
                return true;
            }
        }
        return false;
    }
}