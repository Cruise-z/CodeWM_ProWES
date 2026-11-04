/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    /** The list of snake segments */
    private java.util.List<Point> segments;
    
    /** The direction of snake movement */
    private Direction direction;
    
    /** The initial length of the snake */
    private static final int INITIAL_LENGTH = 3;
    
    /** The initial position of the snake head */
    private static final Point INITIAL_HEAD_POSITION = new Point(10, 10);
    
    /**
     * Constructor for the Snake class.
     * Initializes the snake with default position and direction.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        
        // Initialize snake with default segments
        initializeDefaultSegments();
    }
    
    /**
     * Initializes the snake with default segments.
     * The snake starts with a fixed initial length.
     */
    private void initializeDefaultSegments() {
        // Clear existing segments
        segments.clear();
        
        // Add segments starting from the head position
        Point head = INITIAL_HEAD_POSITION;
        for (int i = 0; i < INITIAL_LENGTH; i++) {
            segments.add(new Point(head.x - i, head.y));
        }
    }
    
    /**
     * Moves the snake one step in its current direction.
     * The head moves forward and the tail follows.
     */
    public void move() {
        if (segments.isEmpty()) {
            return;
        }
        
        // Get the current head position
        Point head = segments.get(0);
        
        // Calculate new head position based on direction
        Point newHead = new Point(head.x, head.y);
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
        
        // Add new head position at the beginning
        segments.add(0, newHead);
        
        // Remove the last segment (tail)
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Increases the length of the snake by adding a new segment at the tail.
     */
    public void grow() {
        if (segments.isEmpty()) {
            return;
        }
        
        // Get the current tail position
        Point tail = segments.get(segments.size() - 1);
        
        // Add new segment at the tail position
        segments.add(tail);
    }
    
    /**
     * Gets the head position of the snake.
     *
     * @return the head position as a Point
     */
    public Point getHead() {
        if (segments.isEmpty()) {
            return null;
        }
        return segments.get(0);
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
     * Sets the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     *
     * @param direction the new direction to set
     */
    public void setDirection(Direction direction) {
        // Prevent 180-degree turns
        if ((this.direction == Direction.UP && direction == Direction.DOWN) ||
            (this.direction == Direction.DOWN && direction == Direction.UP) ||
            (this.direction == Direction.LEFT && direction == Direction.RIGHT) ||
            (this.direction == Direction.RIGHT && direction == Direction.LEFT)) {
            return;
        }
        
        this.direction = direction;
    }
    
    /**
     * Gets all segments of the snake.
     *
     * @return list of snake segments
     */
    public java.util.List<Point> getSegments() {
        return new java.util.ArrayList<>(segments);
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        initializeDefaultSegments();
        direction = Direction.RIGHT;
    }
    
    /**
     * Represents the direction of snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Represents a point on the game grid.
     */
    public static class Point {
        /** X coordinate */
        public final int x;
        
        /** Y coordinate */
        public final int y;
        
        /**
         * Constructs a new Point with given coordinates.
         *
         * @param x x coordinate
         * @param y y coordinate
         */
        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        /**
         * Checks if two points are equal.
         *
         * @param obj the object to compare with
         * @return true if points are equal, false otherwise
         */
        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Point point = (Point) obj;
            return x == point.x && y == point.y;
        }
        
        /**
         * Returns hash code for the point.
         *
         * @return hash code
         */
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}