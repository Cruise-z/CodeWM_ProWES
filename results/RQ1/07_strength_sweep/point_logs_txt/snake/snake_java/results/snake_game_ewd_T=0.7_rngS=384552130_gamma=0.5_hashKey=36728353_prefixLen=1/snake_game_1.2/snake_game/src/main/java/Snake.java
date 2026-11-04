/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and reset functionality.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position head;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** The default size of the snake */
    private static final int DEFAULT_SIZE = 3;
    
    /** The default starting position of the snake */
    private static final Position DEFAULT_START_POSITION = new Position(10, 10);
    
    /** The default starting direction of the snake */
    private static final Direction DEFAULT_DIRECTION = Direction.RIGHT;

    /**
     * Default constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.head = DEFAULT_START_POSITION;
        this.body = new java.util.ArrayList<>();
        this.direction = DEFAULT_DIRECTION;
        
        // Initialize the body with default size
        initializeBody();
    }
    
    /**
     * Initializes the snake body with default segments.
     */
    private void initializeBody() {
        // Clear existing body segments
        body.clear();
        
        // Add the head as the first segment
        body.add(new Position(head.x, head.y));
        
        // Add body segments behind the head
        for (int i = 1; i < DEFAULT_SIZE; i++) {
            switch (direction) {
                case LEFT:
                    body.add(new Position(head.x + i, head.y));
                    break;
                case RIGHT:
                    body.add(new Position(head.x - i, head.y));
                    break;
                case UP:
                    body.add(new Position(head.x, head.y + i));
                    break;
                case DOWN:
                    body.add(new Position(head.x, head.y - i));
                    break;
            }
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the head position and shifts body segments.
     */
    public void move() {
        // Save current head position for body movement
        Position oldHead = new Position(head.x, head.y);
        
        // Move head according to direction
        switch (direction) {
            case LEFT:
                head.x--;
                break;
            case RIGHT:
                head.x++;
                break;
            case UP:
                head.y--;
                break;
            case DOWN:
                head.y++;
                break;
        }
        
        // Shift body segments
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, new Position(body.get(i - 1).x, body.get(i - 1).y));
        }
        
        // Update the first body segment to old head position
        if (!body.isEmpty()) {
            body.set(0, oldHead);
        }
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     */
    public void grow() {
        // Get the last segment (tail) position
        Position tail = body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(new Position(tail.x, tail.y));
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        // Reset head position
        head = DEFAULT_START_POSITION;
        
        // Reset direction
        direction = DEFAULT_DIRECTION;
        
        // Reinitialize body
        initializeBody();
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
     * Gets the body segments of the snake.
     *
     * @return List of body positions
     */
    public java.util.List<Position> getBody() {
        return body;
    }
    
    /**
     * Sets the direction of the snake.
     *
     * @param direction The new direction
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.LEFT && direction != Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction != Direction.LEFT) ||
            (this.direction == Direction.UP && direction != Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction != Direction.UP)) {
            this.direction = direction;
        }
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if collision occurred, false otherwise
     */
    public boolean checkSelfCollision() {
        // Check if head collides with any body segment
        for (int i = 1; i < body.size(); i++) {
            if (head.x == body.get(i).x && head.y == body.get(i).y) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Inner class representing a position on the game grid.
     */
    public static class Position {
        /** X coordinate of the position */
        public int x;
        
        /** Y coordinate of the position */
        public int y;
        
        /**
         * Constructor for Position.
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks equality with another Position object.
         *
         * @param obj The object to compare with
         * @return true if equal, false otherwise
         */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        /**
         * Generates hash code for the Position.
         *
         * @return Hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}