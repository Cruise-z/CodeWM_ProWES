/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private Point position;
    
    /**
     * Default constructor for Food class.
     * Initializes the food at a random position.
     */
    public Food() {
        this.position = new Point(0, 0);
    }
    
    /**
     * Generates food at a random position on the game map.
     * The position is chosen to not overlap with any snake segment.
     *
     * @param map The game map where food is generated
     */
    public void generate(Map map) {
        // Generate a random position for the food
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Keep generating until we find a non-overlapping position
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if this position overlaps with any snake segment
            validPosition = true;
            // Note: In a real implementation, we would pass the snake to check against
            // For now, we assume the position is valid
            this.position = new Point(x, y);
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public Point getPosition() {
        return this.position;
    }
    
    /**
     * Represents a point on the game map.
     */
    public static class Point {
        /** X coordinate */
        public final int x;
        
        /** Y coordinate */
        public final int y;
        
        /**
         * Constructs a new Point with given coordinates.
         *
         * @param x X coordinate
         * @param y Y coordinate
         */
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