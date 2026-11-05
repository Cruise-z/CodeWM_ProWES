/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake parts.
 */
public class Snake {
    // Default initial snake length
    private static final int INITIAL_LENGTH = 3;
    
    // Snake body represented as a list of positions
    private java.util.List<Position> body;
    
    // Current direction of snake movement
    private Direction direction;
    
    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        initializeBody();
    }
    
    /**
     * Initializes the snake body at the starting position.
     */
    private void initializeBody() {
        // Start snake at position (10, 10) - can be adjusted as needed
        int startX = 10;
        int startY = 10;
        
        // Create initial body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(startX - i, startY));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the tail follows.
     */
    public void move() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get current head position
        Position head = body.get(0);
        Position newHead = new Position(head.x, head.y);
        
        // Calculate new head position based on direction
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
        
        // Add new head position
        body.add(0, newHead);
        
        // Remove the tail (last element)
        body.remove(body.size() - 1);
    }
    
    /**
     * Increases the snake size by adding a new segment at the tail.
     */
    public void grow() {
        if (body.isEmpty()) {
            return;
        }
        
        // Get the position of the last segment
        Position tail = body.get(body.size() - 1);
        
        // Add new segment at the same position as the tail
        body.add(tail);
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return Position of the snake's head
     */
    public Position getHead() {
        if (body.isEmpty()) {
            return null;
        }
        return body.get(0);
    }
    
    /**
     * Sets the direction of the snake movement.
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
     * Gets the snake body segments.
     *
     * @return List of positions representing the snake body
     */
    public java.util.List<Position> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if snake collides with itself, false otherwise
     */
    public boolean collidesWithSelf() {
        if (body.isEmpty()) {
            return false;
        }
        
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

/**
 * Position class represents a coordinate on the game grid.
 */
class Position {
    public final int x;
    public final int y;
    
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        
        Position position = (Position) obj;
        return x == position.x && y == position.y;
    }
    
    @Override
    public int hashCode() {
        return 31 * x + y;
    }
}

/**
 * Direction enum represents possible directions of snake movement.
 */
enum Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
}