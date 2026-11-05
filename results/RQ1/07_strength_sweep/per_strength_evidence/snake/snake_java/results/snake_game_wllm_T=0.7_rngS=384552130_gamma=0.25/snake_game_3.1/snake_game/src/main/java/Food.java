/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game grid */
    private Point position;
    
    /** Random number generator for food placement */
    private static final java.util.Random RANDOM = new java.util.Random();
    
    /**
     * Default constructor for the Food class.
     * Initializes food with a random position.
     */
    public Food() {
        this.position = new Point(0, 0);
    }
    
    /**
     * Generates a new food position on the game map.
     * The position is chosen randomly within the map boundaries,
     * ensuring it doesn't overlap with the snake's current segments.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Get the game dimensions from the map
        int width = map.getWidth();
        int height = map.getHeight();
        
        // Keep generating positions until we find one that doesn't collide with snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = RANDOM.nextInt(width);
            int y = RANDOM.nextInt(height);
            
            // Create a temporary point for checking
            Point candidate = new Point(x, y);
            
            // Check if this position is valid (not occupied by snake)
            if (!map.isOccupied(candidate)) {
                position = candidate;
                validPosition = true;
            }
        }
    }
    
    /**
     * Consumes the food, which typically means removing it from the game.
     * In this implementation, we simply mark the food as consumed by setting
     * its position to an invalid location.
     */
    public void consume() {
        // Mark food as consumed by setting to invalid position
        position = new Point(-1, -1);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public Point getPosition() {
        return position;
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