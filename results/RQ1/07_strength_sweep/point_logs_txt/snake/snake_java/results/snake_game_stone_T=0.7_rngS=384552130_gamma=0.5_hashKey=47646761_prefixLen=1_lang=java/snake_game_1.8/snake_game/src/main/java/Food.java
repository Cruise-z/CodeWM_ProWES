/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation of food at random positions and consumption when eaten.
 */
public class Food {
    // Position of the food on the game map
    private Position position;
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's current position.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would ensure the food doesn't
        // spawn on top of the snake or other obstacles
        // For now, we'll just set a random position within bounds
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Generate random coordinates
        int x = (int) (Math.random() * maxX);
        int y = (int) (Math.random() * maxY);
        
        this.position = new Position(x, y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Position object representing the food's location
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     * In this simplified version, this method doesn't do anything special,
     * but it could be extended to handle more complex behaviors.
     */
    public void consume() {
        // In a more complex implementation, this might trigger events
        // or perform cleanup operations
    }
    
    /**
     * Simple class to represent a position on the game map.
     */
    public static class Position {
        public final int x;
        public final int y;
        
        public Position(int x, int y) {
            this.x = x;
            this.y = y;
        }
        
        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        @Override
        public int hashCode() {
            return 31 * x + y;
        }
    }
}