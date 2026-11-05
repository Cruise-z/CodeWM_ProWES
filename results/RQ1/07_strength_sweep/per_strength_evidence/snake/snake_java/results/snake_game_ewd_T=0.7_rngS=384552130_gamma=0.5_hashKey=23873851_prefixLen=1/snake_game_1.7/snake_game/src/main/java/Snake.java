/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position head;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** Default constructor initializes the snake with default values */
    public Snake() {
        this.head = new Position(10, 10);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves, and the body follows the head's previous position.
     */
    public void move() {
        // Save current head position for body movement
        Position oldHead = new Position(head.x, head.y);
        
        // Move head based on direction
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
        
        // Update body positions
        if (!body.isEmpty()) {
            // Move each body segment to the position of the previous segment
            for (int i = body.size() - 1; i > 0; i--) {
                body.set(i, new Position(body.get(i - 1).x, body.get(i - 1).y));
            }
            // Move the first body segment to where the old head was
            body.set(0, oldHead);
        }
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // If snake has no body, add segment at head position
        if (body.isEmpty()) {
            body.add(new Position(head.x, head.y));
        } else {
            // Add new segment at the last position of the body (tail)
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.x, tail.y));
        }
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        this.head = new Position(10, 10);
        this.body.clear();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return The head position
     */
    public Position getHead() {
        return head;
    }
    
    /**
     * Gets the current body segments of the snake.
     *
     * @return The list of body positions
     */
    public java.util.List<Position> getBody() {
        return body;
    }
    
    /**
     * Sets the direction of the snake movement.
     *
     * @param direction The new direction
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
     * Enum representing the possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Inner class to represent a position on the game map.
     */
    public static class Position {
        /** X coordinate of the position */
        public int x;
        
        /** Y coordinate of the position */
        public int y;
        
        /** Constructor to create a new position */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /** Override equals method to compare positions */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        /** Override hashCode method */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}