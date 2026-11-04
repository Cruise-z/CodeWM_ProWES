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
    
    // Initial position of the snake
    private static final Position INITIAL_POSITION = new Position(10, 10);

    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        this.body = new Position[INITIAL_LENGTH];
        this.direction = Direction.RIGHT;
        
        // Initialize the snake body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            this.body[i] = new Position(INITIAL_POSITION.x - i, INITIAL_POSITION.y);
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Shift all body segments except the head one position forward
        for (int i = body.length - 1; i > 0; i--) {
            body[i] = new Position(body[i - 1].x, body[i - 1].y);
        }
        
        // Move the head based on the current direction
        switch (direction) {
            case UP:
                body[0] = new Position(body[0].x, body[0].y - 1);
                break;
            case DOWN:
                body[0] = new Position(body[0].x, body[0].y + 1);
                break;
            case LEFT:
                body[0] = new Position(body[0].x - 1, body[0].y);
                break;
            case RIGHT:
                body[0] = new Position(body[0].x + 1, body[0].y);
                break;
        }
    }

    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Create a new array with one additional slot
        Position[] newBody = new Position[body.length + 1];
        
        // Copy existing segments
        System.arraycopy(body, 0, newBody, 0, body.length);
        
        // Add new segment at the end (tail)
        Position tail = body[body.length - 1];
        newBody[newBody.length - 1] = new Position(tail.x, tail.y);
        
        // Replace old body with new one
        this.body = newBody;
    }

    /**
     * Gets the head position of the snake.
     *
     * @return the head position
     */
    public Position getHead() {
        return body[0];
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Avoid 180-degree turns
        if ((this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP) ||
            (this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT)) {
            this.direction = direction;
        }
    }

    /**
     * Checks if the snake collides with itself.
     *
     * @return true if collision detected, false otherwise
     */
    public boolean collidesWithSelf() {
        Position head = getHead();
        for (int i = 1; i < body.length; i++) {
            if (head.equals(body[i])) {
                return true;
            }
        }
        return false;
    }
}