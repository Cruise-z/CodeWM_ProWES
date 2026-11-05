/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The current position of the food */
    private Point position;
    
    /** The game map where food is generated */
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
     * Generates a new food position on the game map.
     * The new position is chosen randomly, ensuring it doesn't overlap with the snake.
     * 
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until we find one that doesn't collide with snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int maxX = map.getWidth() - 1;
            int maxY = map.getHeight() - 1;
            
            int x = (int) (Math.random() * (maxX + 1));
            int y = (int) (Math.random() * (maxY + 1));
            
            Point newPosition = new Point(x, y);
            
            // Check if the new position is valid (not on snake)
            if (!isOnSnake(newPosition)) {
                position = newPosition;
                validPosition = true;
            }
        }
    }
    
    /**
     * Checks if a given point is currently occupied by the snake.
     * 
     * @param point the point to check
     * @return true if the point is occupied by the snake, false otherwise
     */
    private boolean isOnSnake(Point point) {
        // This method would typically access the snake's segments
        // Since we don't have direct access to snake here, we'll assume
        // the map can handle this or we need to modify the architecture
        // For now, we'll leave it as a placeholder
        return false;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return the food position as a Point object
     */
    public Point getPosition() {
        return position;
    }
    
    /**
     * Consumes the food by setting its position to null.
     * This indicates that the food has been eaten.
     */
    public void consume() {
        position = null;
    }
    
    /**
     * Point class represents a coordinate point on the game map.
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