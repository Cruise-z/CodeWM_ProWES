/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and head position tracking.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position headPosition;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction the snake is currently moving */
    private Direction direction;
    
    /** Default constructor for the Snake class */
    public Snake() {
        // Initialize the snake with a default position and direction
        this.headPosition = new Position(10, 10);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Add initial body segment
        this.body.add(new Position(9, 10));
        this.body.add(new Position(8, 10));
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        // Calculate new head position based on current direction
        Position newHead = new Position(headPosition.x, headPosition.y);
        switch (direction) {
            case UP:
                newHead.y -= 1;
                break;
            case DOWN:
                newHead.y += 1;
                break;
            case LEFT:
                newHead.x -= 1;
                break;
            case RIGHT:
                newHead.x += 1;
                break;
        }
        
        // Update head position
        headPosition = newHead;
        
        // Move body segments (each segment takes position of previous one)
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, new Position(body.get(i - 1).x, body.get(i - 1).y));
        }
        
        // Update first body segment to old head position
        if (!body.isEmpty()) {
            body.set(0, new Position(headPosition.x, headPosition.y));
        }
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Add new segment at the tail (last element in body list)
        if (!body.isEmpty()) {
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.x, tail.y));
        } else {
            // If no body segments, add segment behind head
            Position tail = new Position(headPosition.x, headPosition.y);
            body.add(tail);
        }
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return The head position as a Position object
     */
    public Position getHeadPosition() {
        return headPosition;
    }
    
    /**
     * Sets the direction the snake should move.
     *
     * @param direction The new direction for the snake
     */
    public void setDirection(Direction direction) {
        this.direction = direction;
    }
    
    /**
     * Gets the current direction of the snake.
     *
     * @return The current direction as a Direction enum
     */
    public Direction getDirection() {
        return direction;
    }
    
    /**
     * Position class represents a coordinate position in the game grid.
     */
    public static class Position {
        /** X coordinate */
        public int x;
        
        /** Y coordinate */
        public int y;
        
        /**
         * Creates a new Position with specified coordinates.
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks if this position equals another position.
         *
         * @param obj The other position to compare with
         * @return True if positions are equal, false otherwise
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
         * Returns hash code for this position.
         *
         * @return Hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
    
    /**
     * Direction enum represents possible movement directions for the snake.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}