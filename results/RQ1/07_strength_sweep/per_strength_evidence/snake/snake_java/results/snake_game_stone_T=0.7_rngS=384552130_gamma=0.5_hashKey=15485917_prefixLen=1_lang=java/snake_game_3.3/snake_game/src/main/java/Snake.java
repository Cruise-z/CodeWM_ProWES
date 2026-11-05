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
    
    /** The initial size of the snake */
    private static final int INITIAL_SIZE = 3;
    
    /** The default starting position of the snake */
    private static final Position DEFAULT_START_POSITION = new Position(10, 10);

    /**
     * Constructor for Snake.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.head = DEFAULT_START_POSITION;
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize the body with default size
        initializeBody();
    }
    
    /**
     * Initializes the snake's body segments.
     */
    private void initializeBody() {
        body.clear();
        body.add(new Position(head.x, head.y));
        for (int i = 1; i < INITIAL_SIZE; i++) {
            body.add(new Position(head.x - i, head.y));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the head position and shifts body segments.
     */
    public void move() {
        // Save current head position
        Position oldHead = new Position(head.x, head.y);
        
        // Calculate new head position based on direction
        switch (direction) {
            case UP:
                head = new Position(head.x, head.y - 1);
                break;
            case DOWN:
                head = new Position(head.x, head.y + 1);
                break;
            case LEFT:
                head = new Position(head.x - 1, head.y);
                break;
            case RIGHT:
                head = new Position(head.x + 1, head.y);
                break;
        }
        
        // Shift body segments
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, new Position(body.get(i - 1).x, body.get(i - 1).y));
        }
        
        // Update head position
        body.set(0, oldHead);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Add new segment at the tail
        Position tail = body.get(body.size() - 1);
        body.add(new Position(tail.x, tail.y));
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        this.head = DEFAULT_START_POSITION;
        this.direction = Direction.RIGHT;
        initializeBody();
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
    
    /**
     * Enum representing the possible directions the snake can move.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Inner class representing a position on the game map.
     */
    public static class Position {
        /** X coordinate */
        public final int x;
        
        /** Y coordinate */
        public final int y;
        
        /**
         * Constructor for Position.
         *
         * @param x the x coordinate
         * @param y the y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks if two positions are equal.
         *
         * @param obj the other position to compare with
         * @return true if positions are equal, false otherwise
         */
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
        
        /**
         * Generates hash code for the position.
         *
         * @return the hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}