/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Point position;
    
    /** The game map used for generating food positions */
    private Map map;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a null position.
     */
    public Food() {
        this.position = null;
        this.map = null;
    }
    
    /**
     * Generates a new food position on the map.
     * The position is chosen randomly, ensuring it doesn't overlap with the snake.
     * 
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that's not occupied by the snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int maxX = map.getWidth() - 1;
            int maxY = map.getHeight() - 1;
            int x = (int) (Math.random() * (maxX + 1));
            int y = (int) (Math.random() * (maxY + 1));
            
            // Create a temporary point for checking
            Point newPosition = new Point(x, y);
            
            // Check if this position is valid (not occupied by snake)
            if (isValidPosition(newPosition)) {
                this.position = newPosition;
                validPosition = true;
            }
        }
    }
    
    /**
     * Checks if a given position is valid for placing food.
     * A position is valid if it's not occupied by any snake segment.
     * 
     * @param position The position to check
     * @return true if the position is valid, false otherwise
     */
    private boolean isValidPosition(Point position) {
        // Get the snake segments
        java.util.List<Snake.Point> snakeSegments = map.getSnakeSegments();
        
        // Check if any snake segment occupies this position
        for (Snake.Point segment : snakeSegments) {
            if (segment.equals(position)) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Consumes the food by setting its position to null.
     * This indicates that the food has been eaten.
     */
    public void consume() {
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return The position of the food as a Point, or null if food is consumed
     */
    public Point getPosition() {
        return this.position;
    }
    
    /**
     * Point class to represent coordinates in the game.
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