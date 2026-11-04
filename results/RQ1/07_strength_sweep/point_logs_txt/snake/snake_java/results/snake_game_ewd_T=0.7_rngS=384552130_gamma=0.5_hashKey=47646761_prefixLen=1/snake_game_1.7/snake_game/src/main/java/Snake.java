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
        // Save the current head position before moving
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
            // Shift all body segments to follow the previous segment
            for (int i = body.size() - 1; i > 0; i--) {
                body.set(i, new Position(body.get(i - 1).x, body.get(i - 1).y));
            }
            // Move the first body segment to where the old head was
            body.set(0, oldHeadPosition);
        }
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        // If snake has no body yet, add first segment at head position
        if (body.isEmpty()) {
            body.add(new Position(headPosition.x, headPosition.y));
        } else {
            // Add new segment at the end of the body
            Position lastSegment = body.get(body.size() - 1);
            body.add(new Position(lastSegment.x, lastSegment.y));
        }
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (can't go directly opposite).
     *
     * @param newDirection The intended direction of movement
     */
    public void setDirection(Direction newDirection) {
        // Avoid reversing direction directly
        if ((direction == Direction.UP && newDirection != Direction.DOWN) ||
            (direction == Direction.DOWN && newDirection != Direction.UP) ||
            (direction == Direction.LEFT && newDirection != Direction.RIGHT) ||
            (direction == Direction.RIGHT && newDirection != Direction.LEFT)) {
            this.direction = newDirection;
        }
    }
    
    /**
     * Returns the current head position of the snake.
     *
     * @return Position object representing the head position
     */
    public Position getHeadPosition() {
        return headPosition;
    }
    
    /**
     * Returns all body segments of the snake including the head.
     *
     * @return List of positions representing all body segments
     */
    public java.util.List<Position> getBody() {
        java.util.List<Position> fullBody = new java.util.ArrayList<>();
        fullBody.add(headPosition);
        fullBody.addAll(body);
        return fullBody;
    }
    
    /**
     * Enum representing possible directions of movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Inner class representing a coordinate position on the game map.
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
}