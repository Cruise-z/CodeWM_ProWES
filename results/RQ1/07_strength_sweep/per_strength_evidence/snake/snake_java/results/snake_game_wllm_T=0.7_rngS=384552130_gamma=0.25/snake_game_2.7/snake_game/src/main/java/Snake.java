/**
 * Snake class represents the snake entity in the game.
 * It handles snake movement, growth, and provides access to snake segments.
 */
public class Snake {
    /** The list of snake segments */
    private java.util.List<Point> segments;
    
    /** The current direction of the snake movement */
    private Direction direction;
    
    /** The next direction the snake should take */
    private Direction nextDirection;
    
    /**
     * Default constructor for the Snake class.
     * Initializes the snake with a default position and direction.
     */
    public Snake() {
        this.segments = new java.util.ArrayList<>();
        this.direction = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        
        // Initialize snake with 3 segments at the center of the map
        int startX = 10;
        int startY = 10;
        segments.add(new Point(startX, startY));
        segments.add(new Point(startX - 1, startY));
        segments.add(new Point(startX - 2, startY));
    }
    
    /**
     * Moves the snake one step in its current direction.
     * Updates the position of each segment based on the previous segment's position.
     */
    public void move() {
        // Update direction
        direction = nextDirection;
        
        // Get the head position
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
        
        // Add new head position
        segments.add(0, newHead);
        
        // Remove tail segment (unless snake grows)
        segments.remove(segments.size() - 1);
    }
    
    /**
     * Makes the snake grow by adding a new segment at the tail.
     */
    public void grow() {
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
        
        this.nextDirection = direction;
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean checkSelfCollision() {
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
     * Gets the current length of the snake.
     *
     * @return The number of segments in the snake
     */
    public int getLength() {
        return segments.size();
    }
    
    /**
     * Resets the snake to its initial state.
     */
    public void reset() {
        segments.clear();
        direction = Direction.RIGHT;
        nextDirection = Direction.RIGHT;
        
        // Re-initialize snake segments
        int startX = 10;
        int startY = 10;
        segments.add(new Point(startX, startY));
        segments.add(new Point(startX - 1, startY));
        segments.add(new Point(startX - 2, startY));
    }
    
    /**
     * Represents the direction of snake movement.
     */
    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
    
    /**
     * Point class to represent coordinates on the game map.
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
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Point point = (Point) obj;
            return x == point.x && y == point.y;
        }
        
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}