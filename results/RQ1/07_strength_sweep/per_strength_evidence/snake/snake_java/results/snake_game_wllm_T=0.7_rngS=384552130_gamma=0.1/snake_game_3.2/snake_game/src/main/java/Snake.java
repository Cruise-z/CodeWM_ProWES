/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position position;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The length of the snake */
    private int length;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;

    /**
     * Default constructor for the Snake class.
     * Initializes the snake with a default position, direction, and length.
     */
    public Snake() {
        this.position = new Position(10, 10);
        this.direction = Direction.RIGHT;
        this.length = 1;
        this.body = new java.util.ArrayList<>();
        this.body.add(new Position(10, 10));
    }

    /**
     * Moves the snake one step in its current direction.
     * Updates the head position and shifts the body segments.
     */
    public void move() {
        // Save current head position
        Position oldHead = new Position(position.x, position.y);
        
        // Move head based on direction
        switch (direction) {
            case UP:
                position.y--;
                break;
            case DOWN:
                position.y++;
                break;
            case LEFT:
                position.x--;
                break;
            case RIGHT:
                position.x++;
                break;
        }
        
        // Add new head position to body
        body.add(0, new Position(position.x, position.y));
        
        // Remove tail if snake hasn't grown
        if (body.size() > length) {
            body.remove(body.size() - 1);
        }
    }

    /**
     * Increases the length of the snake by one segment.
     * This is called when the snake eats food.
     */
    public void grow() {
        length++;
    }

    /**
     * Gets the current position of the snake's head.
     *
     * @return The current head position
     */
    public Position getPosition() {
        return position;
    }

    /**
     * Sets the direction of the snake movement.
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
     * Gets the current length of the snake.
     *
     * @return The current length of the snake
     */
    public int getLength() {
        return length;
    }

    /**
     * Gets the body segments of the snake.
     *
     * @return The list of body positions
     */
    public java.util.List<Position> getBody() {
        return body;
    }
}