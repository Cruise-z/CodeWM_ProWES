/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The list of body segments representing the snake */
    private java.util.List<Position> body;
    
    /** The current direction of the snake's movement */
    private Direction direction;
    
    /** The default initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The default initial position of the snake's head */
    private static final Position INITIAL_POSITION = new Position(10, 10);

    /**
     * Constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        reset();
    }

    /**
     * Resets the snake to its initial state.
     * Sets the snake to its initial length and position.
     */
    public void reset() {
        body.clear();
        // Initialize snake body with default length
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(INITIAL_POSITION.getX() - i, INITIAL_POSITION.getY()));
        }
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Get the current head position
        Position head = body.get(0);
        
        // Calculate new head position based on direction
        Position newHead = new Position(head.getX(), head.getY());
        switch (direction) {
            case UP:
                newHead.setY(newHead.getY() - 1);
                break;
            case DOWN:
                newHead.setY(newHead.getY() + 1);
                break;
            case LEFT:
                newHead.setX(newHead.getX() - 1);
                break;
            case RIGHT:
                newHead.setX(newHead.getX() + 1);
                break;
        }
        
        // Add new head position to the front
        body.add(0, newHead);
        
        // Remove the tail (last element)
        body.remove(body.size() - 1);
    }

    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the position of the tail
        Position tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(tail);
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction The new direction for the snake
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
     * Gets the current head position of the snake.
     *
     * @return The position of the snake's head
     */
    public Position getHead() {
        return body.get(0);
    }

    /**
     * Gets the entire body of the snake.
     *
     * @return The list of positions representing the snake's body
     */
    public java.util.List<Position> getBody() {
        return new java.util.ArrayList<>(body);
    }

    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake collides with itself, false otherwise
     */
    public boolean checkSelfCollision() {
        Position head = getHead();
        // Check if head collides with any body segment except the head itself
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }
}