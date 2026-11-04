/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake properties.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position headPosition;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;

    /**
     * Constructor for the Snake class.
     * Initializes the snake with a default position, body, and direction.
     */
    public Snake() {
        // Initialize snake at the center of the map
        this.headPosition = new Position(10, 10);
        this.body = new java.util.ArrayList<>();
        this.body.add(new Position(10, 10));
        this.direction = Direction.RIGHT;
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the head position and shifts the body segments accordingly.
     */
    public void move() {
        // Save current head position
        Position oldHead = new Position(headPosition.x, headPosition.y);
        
        // Move head according to direction
        switch (direction) {
            case UP:
                headPosition.y--;
                break;
            case DOWN:
                headPosition.y++;
                break;
            case LEFT:
                headPosition.x--;
                break;
            case RIGHT:
                headPosition.x++;
                break;
        }
        
        // Shift body segments
        if (!body.isEmpty()) {
            // Add new head position to body
            body.add(0, oldHead);
            // Remove last segment
            body.remove(body.size() - 1);
        }
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     * This method is called when the snake eats food.
     */
    public void grow() {
        // Add a new segment at the tail position
        if (!body.isEmpty()) {
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.x, tail.y));
        }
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
}