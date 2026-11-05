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
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied by the snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if this position is not occupied by the snake
            validPosition = true;
            // We need to check against all snake segments
            for (Point segment : map.getSnakeSegments()) {
                if (segment.x == x && segment.y == y) {
                    validPosition = false;
                    break;
                }
            }
            
            // Also ensure it's not at the same position as existing food
            if (position != null && position.x == x && position.y == y) {
                validPosition = false;
            }
        }
        
        // Set the new position
        position = new Point(x, y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public Point getPosition() {
        return position;
    }
    
    /**
     * Represents a point on the game grid.
     */
    public static class Point {
        public final int x;
        public final int y;
        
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