/**
 * Snake represents the player-controlled entity in the game.
 * It handles movement, growth, and provides information about its position.
 */
public class Snake {
    // Default initial position of the snake (x, y)
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Current position of the snake's head
    private Position headPosition;
    
    // Direction of movement (initially moving right)
    private Direction direction;
    
    // Body segments of the snake (excluding head)
    private java.util.List<Position> body;
    
    /**
     * Constructor initializes the snake with default values.
     */
    public Snake() {
        this.headPosition = new Position(INITIAL_X, INITIAL_Y);
        this.direction = Direction.RIGHT;
        this.body = new java.util.ArrayList<>();
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves, and the body follows the head's previous position.
     */
    public void move() {
        // Save current head position for body movement
        Position oldHeadPosition = new Position(headPosition.x, headPosition.y);
        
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
        
        // Move body segments
        if (!body.isEmpty()) {
            // Move the last segment to where the head was
            body.add(0, new Position(oldHeadPosition.x, oldHeadPosition.y));
            // Remove the last segment
            body.remove(body.size() - 1);
        }
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // If body is empty, add segment at the head's previous position
        if (body.isEmpty()) {
            // Add a segment behind the head
            switch (direction) {
                case UP:
                    body.add(new Position(headPosition.x, headPosition.y + 1));
                    break;
                case DOWN:
                    body.add(new Position(headPosition.x, headPosition.y - 1));
                    break;
                case LEFT:
                    body.add(new Position(headPosition.x + 1, headPosition.y));
                    break;
                case RIGHT:
                    body.add(new Position(headPosition.x - 1, headPosition.y));
                    break;
            }
        } else {
            // Add segment at the tail (last element in body)
            Position tail = body.get(body.size() - 1);
            body.add(new Position(tail.x, tail.y));
        }
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param newDirection The new direction to set
     */
    public void setDirection(Direction newDirection) {
        // Prevent 180-degree turns
        if ((direction == Direction.UP && newDirection != Direction.DOWN) ||
            (direction == Direction.DOWN && newDirection != Direction.UP) ||
            (direction == Direction.LEFT && newDirection != Direction.RIGHT) ||
            (direction == Direction.RIGHT && newDirection != Direction.LEFT)) {
            this.direction = newDirection;
        }
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return Position object representing the head's location
     */
    public Position getHeadPosition() {
        return new Position(headPosition.x, headPosition.y);
    }
    
    /**
     * Gets the body segments of the snake.
     *
     * @return List of Position objects representing body segments
     */
    public java.util.List<Position> getBody() {
        return new java.util.ArrayList<>(body);
    }
    
    /**
     * Checks if the snake has collided with itself.
     * Collision occurs when the head touches any body segment.
     *
     * @return true if collision detected, false otherwise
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
        public final int x;
        public final int y;
        
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
    
    /**
     * Enum representing possible directions for snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}