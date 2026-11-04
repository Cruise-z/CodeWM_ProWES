/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private Point position;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a random position.
     */
    public Food() {
        this.position = new Point(0, 0);
    }
    
    /**
     * Generates a new food position on the game map.
     * The position is chosen randomly, ensuring it doesn't overlap with the snake.
     *
     * @param map The game map where food is generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if the generated position is not occupied by the snake
            if (!map.isOccupied(x, y)) {
                position = new Point(x, y);
                validPosition = true;
            }
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public Point getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (currently does nothing, but can be extended for future features).
     */
    public void consume() {
        // Placeholder for future implementation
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