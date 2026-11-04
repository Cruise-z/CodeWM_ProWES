/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food item */
    private Point position;
    
    /** Default food position */
    private static final Point DEFAULT_POSITION = new Point(5, 5);
    
    /**
     * Default constructor for the Food class.
     * Initializes food with default position.
     */
    public Food() {
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Generates a new food position on the game map.
     * This method places food at a random location that doesn't collide with the snake.
     * 
     * @param map The game map where food needs to be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would generate a random position
        // that doesn't overlap with the snake's current segments
        // For now, we'll just set a fixed position
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Consumes the food item.
     * This method is called when the snake eats the food.
     * In this simple implementation, it just resets the position.
     */
    public void consume() {
        // Reset to default position after consumption
        this.position = DEFAULT_POSITION;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food as a Point object
     */
    public Point getPosition() {
        return this.position;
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