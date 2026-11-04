/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The head of the snake */
    private Position head;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;

    /**
     * Constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.head = new Position(0, 0);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the head position and shifts body segments.
     */
    public void move() {
        // Save current head position as previous head
        Position previousHead = new Position(head.x, head.y);
        
        // Move head according to direction
        switch (direction) {
            case UP:
                head.y--;
                break;
            case DOWN:
                head.y++;
                break;
            case LEFT:
                head.x--;
                break;
            case RIGHT:
                head.x++;
                break;
        }
        
        // Shift body segments
        if (!body.isEmpty()) {
            // Move each body segment to the position of the previous segment
            for (int i = body.size() - 1; i > 0; i--) {
                body.set(i, new Position(body.get(i - 1).x, body.get(i - 1).y));
            }
            // Move the first body segment to the previous head position
            body.set(0, previousHead);
        }
    }

    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // If body is empty, add a segment behind the head
        if (body.isEmpty()) {
            Position tail = new Position(head.x, head.y);
            switch (direction) {
                case UP:
                    tail.y++;
                    break;
                case DOWN:
                    tail.y--;
                    break;
                case LEFT:
                    tail.x++;
                    break;
                case RIGHT:
                    tail.x--;
                    break;
            }
            body.add(tail);
        } else {
            // Add a segment at the end of the body
            Position tail = new Position(body.get(body.size() - 1).x, body.get(body.size() - 1).y);
            body.add(tail);
        }
    }

    /**
     * Sets the initial position of the snake at the center of the map.
     * Also initializes the body segments.
     *
     * @param map the game map to determine center position
     */
    public void setInitialPosition(Map map) {
        // Calculate center position of the map
        int centerX = map.getWidth() / 2;
        int centerY = map.getHeight() / 2;
        
        // Set head position at center
        head.x = centerX;
        head.y = centerY;
        
        // Initialize body segments
        body.clear();
        for (int i = 1; i < INITIAL_LENGTH; i++) {
            body.add(new Position(centerX - i, centerY));
        }
    }

    /**
     * Gets the current head position of the snake.
     *
     * @return the head position
     */
    public Position getHead() {
        return head;
    }

    /**
     * Gets the body segments of the snake.
     *
     * @return the body segments
     */
    public java.util.List<Position> getBody() {
        return body;
    }

    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction the new direction to move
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