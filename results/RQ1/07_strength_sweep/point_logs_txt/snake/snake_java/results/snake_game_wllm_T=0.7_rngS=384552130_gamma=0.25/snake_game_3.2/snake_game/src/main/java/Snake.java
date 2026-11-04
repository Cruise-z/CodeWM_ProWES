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
        
        // Add new head position at the beginning
        segments.add(0, newHead);
        
        // Remove the tail segment (last element)
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     * This is called when the snake eats food.
     */
    public void grow() {
        if (segments.isEmpty()) {
            return;
        }
        
        // Get the tail position
        Point tail = segments.get(segments.size() - 1);
        
        // Add new segment at the tail position
        segments.add(new Point(tail.x, tail.y));
    }
    
    /**
     * Gets the head position of the snake.
     * 
     * @return The head position as a Point object
     */
    public Point getHead() {
        if (segments.isEmpty()) {
            return null;
        }
        return segments.get(0);
    }
    
    /**
     * Changes the direction of the snake.
     * Prevents 180-degree turns (e.g., from right to left).
     * 
     * @param direction The new direction to set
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
     * Gets the current direction of the snake.
     * 
     * @return The current direction
     */
    public Direction getDirection() {
        return this.direction;
    }
    
    /**
     * Checks if the snake has collided with itself.
     * 
     * @return true if collision occurred, false otherwise
     */
    public boolean checkSelfCollision() {
        if (segments.size() < 2) {
            return false;
        }
        
        Point head = getHead();
        // Check if head collides with any body segment
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        initializeDefaultSegments();
        this.direction = Direction.RIGHT;
    }
    
    /**
     * Represents the direction of snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Represents a point in the game grid.
     */
    public static class Point {
        public int x;
        public int y;
        
        public Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Point point = (Point) obj;
            return x == point.x && y == point.y;
        }
        
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}