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
    
    /** Default constructor initializes the snake at the center of the map */
    public Snake() {
        this.head = new Position(10, 10);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Initializes the snake with its starting position.
     */
    public void initialize() {
        // Reset snake to initial state
        this.head = new Position(10, 10);
        this.body.clear();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     */
    public void move() {
        // Save current head position as the new body segment
        body.add(new Position(head.x, head.y));
        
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
        
        // Remove the last body segment if snake hasn't grown
        if (body.size() > 0) {
            body.remove(0);
        }
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Add a new segment at the tail position
        if (body.size() > 0) {
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.x, tail.y));
        } else {
            // If no body segments, add segment behind head
            Position newSegment = new Position(head.x, head.y);
            body.add(newSegment);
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
     * Gets the current body segments of the snake.
     *
     * @return the body segments
     */
    public java.util.List<Position> getBody() {
        return body;
    }
    
    /**
     * Sets the direction of the snake movement.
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
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if collision with self, false otherwise
     */
    public boolean collidesWithSelf() {
        for (Position segment : body) {
            if (head.equals(segment)) {
                return true;
            }
        }
        return false;
    }
}

/**
 * Position class represents a coordinate position on the game map.
 */
class Position {
    /** X coordinate */
    public int x;
    
    /** Y coordinate */
    public int y;
    
    /** Constructor to initialize position */
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /** Checks equality of two positions */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Position position = (Position) obj;
        return x == position.x && y == position.y;
    }
    
    /** Generates hash code for position */
    @Override
    public int hashCode() {
        return java.util.Objects.hash(x, y);
    }
}

/**
 * Direction enum represents possible movement directions for the snake.
 */
enum Direction {
    UP, DOWN, LEFT, RIGHT
}