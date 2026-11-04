/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and position tracking.
 */
public class Snake {
    /** The current position of the snake's head */
    private Position headPosition;
    
    /** The body segments of the snake */
    private java.util.List<Position> body;
    
    /** The direction in which the snake is moving */
    private Direction direction;
    
    /** Default constructor for the Snake class */
    public Snake() {
        this.headPosition = new Position(10, 10);
        this.body = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        // Initialize body with initial segments
        body.add(new Position(9, 10));
        body.add(new Position(8, 10));
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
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
        
        // Move body segments: each segment takes the position of the previous one
        for (int i = body.size() - 1; i > 0; i--) {
            body.set(i, new Position(body.get(i - 1).x, body.get(i - 1).y));
        }
        
        // First body segment takes old head position
        if (!body.isEmpty()) {
            body.set(0, oldHead);
        }
    }
    
    /**
     * Grows the snake by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        // Get the position of the last body segment
        Position tail = body.isEmpty() ? headPosition : body.get(body.size() - 1);
        
        // Add new segment at the tail position
        body.add(new Position(tail.x, tail.y));
    }
    
    /**
     * Resets the snake to its initial state.
     * This includes resetting position, direction and body.
     */
    public void reset() {
        this.headPosition = new Position(10, 10);
        this.body.clear();
        this.direction = Direction.RIGHT;
        // Reinitialize body
        body.add(new Position(9, 10));
        body.add(new Position(8, 10));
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
     * Sets the direction of the snake movement.
     *
     * @param direction The new direction to set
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
     * Collision occurs if head touches any body segment.
     *
     * @return true if collision occurred, false otherwise
     */
    public boolean checkSelfCollision() {
        for (Position segment : body) {
            if (headPosition.equals(segment)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Inner class representing a position in the game grid.
     */
    public static class Position {
        /** X coordinate */
        public int x;
        
        /** Y coordinate */
        public int y;
        
        /**
         * Constructs a new Position with given coordinates.
         *
         * @param x The x coordinate
         * @param y The y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks if this position equals another position.
         *
         * @param obj The other position to compare with
         * @return true if positions are equal, false otherwise
         */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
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
     * Enum representing possible directions of snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}