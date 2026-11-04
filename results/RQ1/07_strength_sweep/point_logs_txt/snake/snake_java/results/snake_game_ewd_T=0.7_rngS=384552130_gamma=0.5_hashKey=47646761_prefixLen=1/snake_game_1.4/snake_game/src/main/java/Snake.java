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
     * Constructor initializes the snake with a default position and empty body.
     */
    public Snake() {
        this.headPosition = new Position(INITIAL_X, INITIAL_Y);
        this.bodySegments = new java.util.ArrayList<>();
    }

    /**
     * Moves the snake one step in its current direction.
     * The head moves forward, and the body follows.
     */
    public void move() {
        // For simplicity, we'll assume the snake always moves right
        // In a real implementation, this would depend on the current direction
        headPosition = new Position(headPosition.x + 1, headPosition.y);
        
        // Move body segments to follow the head
        // Shift all body segments one position back
        for (int i = bodySegments.size() - 1; i > 0; i--) {
            bodySegments.set(i, bodySegments.get(i - 1));
        }
        
        // Set the first body segment to the old head position
        if (!bodySegments.isEmpty()) {
            bodySegments.set(0, new Position(headPosition.x - 1, headPosition.y));
        }
    }

    /**
     * Increases the length of the snake by adding a new body segment.
     * The new segment is added at the tail position.
     */
    public void grow() {
        // Add a new segment at the tail position
        // If no body segments exist, add at the head's previous position
        if (bodySegments.isEmpty()) {
            bodySegments.add(new Position(headPosition.x - 1, headPosition.y));
        } else {
            // Add at the last segment's position
            Position tail = bodySegments.get(bodySegments.size() - 1);
            bodySegments.add(new Position(tail.x, tail.y));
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
     * Inner class to represent a position in the game grid.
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