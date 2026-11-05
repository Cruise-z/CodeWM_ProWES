/**
 * Snake represents the player-controlled entity in the game.
 * It handles movement, growth, and provides information about its position.
 */
public class Snake {
    // Default initial position of the snake
    private static final int INITIAL_X = 10;
    private static final int INITIAL_Y = 10;
    
    // Current position of the snake's head
    private Position headPosition;
    
    // Body segments of the snake (excluding head)
    private java.util.List<Position> bodySegments;
    
    /**
     * Constructor initializes the snake at the default position.
     */
    public Snake() {
        this.headPosition = new Position(INITIAL_X, INITIAL_Y);
        this.bodySegments = new java.util.ArrayList<>();
    }
    
    /**
     * Moves the snake one step in the current direction.
     * The head moves forward and the body follows.
     */
    public void move() {
        // For simplicity, we assume the snake always moves right
        // In a full implementation, this would depend on direction input
        headPosition = new Position(headPosition.x + 1, headPosition.y);
        
        // Move body segments to follow the head
        // This is simplified - in a real implementation,
        // we'd need to handle direction and proper body movement
        if (!bodySegments.isEmpty()) {
            // Shift all body segments one position back
            for (int i = bodySegments.size() - 1; i > 0; i--) {
                bodySegments.set(i, bodySegments.get(i - 1));
            }
            // Move the first body segment to where the head was
            bodySegments.set(0, new Position(headPosition.x - 1, headPosition.y));
        }
    }
    
    /**
     * Increases the length of the snake by adding a new segment.
     * The new segment is added at the tail position.
     */
    public void grow() {
        // Add a new segment at the tail position
        // For simplicity, we'll add at the last known body position or head position
        if (bodySegments.isEmpty()) {
            // If no body segments, add one behind the head
            bodySegments.add(new Position(headPosition.x - 1, headPosition.y));
        } else {
            // Add at the end of the body
            Position tail = bodySegments.get(bodySegments.size() - 1);
            bodySegments.add(new Position(tail.x - 1, tail.y));
        }
    }
    
    /**
     * Gets the current head position of the snake.
     *
     * @return Position object representing the head coordinates
     */
    public Position getHeadPosition() {
        return headPosition;
    }
    
    /**
     * Inner class representing a coordinate position on the game map.
     */
    public static class Position {
        public final int x;
        public final int y;
        
        /**
         * Constructor for creating a position with specified coordinates.
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks equality between two positions.
         *
         * @param obj Object to compare with
         * @return true if both positions have the same coordinates, false otherwise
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
         * Generates a hash code based on the position coordinates.
         *
         * @return Hash code value
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}