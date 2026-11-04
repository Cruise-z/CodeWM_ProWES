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
    
    /** The initial position of the snake */
    private static final Position INITIAL_POSITION = new Position(10, 10);
    
    /** The possible directions the snake can move */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Constructor for the Snake class.
     * Initializes the snake with default values.
     */
    public Snake() {
        this.head = INITIAL_POSITION;
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(INITIAL_POSITION.x - i, INITIAL_POSITION.y));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     */
    public void move() {
        // Calculate new head position based on direction
        Position newHead = new Position(head.x, head.y);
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
        
        // Update head position
        head = newHead;
        
        // Shift body segments
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, body.get(i - 1));
        }
        
        // Update first body segment to old head position
        if (!body.isEmpty()) {
            body.set(0, new Position(head.x, head.y));
        }
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
        // Add new segment at the end of the body
        Position tail = body.get(body.size() - 1);
        body.add(new Position(tail.x, tail.y));
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        this.head = INITIAL_POSITION;
        this.body.clear();
        this.direction = Direction.RIGHT;
        
        // Reinitialize body segments
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            body.add(new Position(INITIAL_POSITION.x - i, INITIAL_POSITION.y));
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
     * Sets the direction the snake should move next.
     *
     * @param direction the new direction
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return the current direction
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Position class represents a coordinate in the game grid.
     */
    public static class Position {
        /** The x-coordinate */
        public int x;
        
        /** The y-coordinate */
        public int y;
        
        /**
         * Constructor for Position.
         *
         * @param x the x-coordinate
         * @param y the y-coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks if this position equals another object.
         *
         * @param obj the object to compare with
         * @return true if equal, false otherwise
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
         * Returns the hash code value for this position.
         *
         * @return the hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}