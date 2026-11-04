/**
 * Food represents the edible item in the game that the snake can consume.
 * It handles generation of food at random positions and consumption when eaten.
 */
public class Food {
    // Position of the food on the game map
    private Position position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's current position or body segments.
     *
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Create temporary position to check
            Position newPosition = new Position(x, y);
            
            // Check if position is valid (not on snake)
            if (!map.isSnakeAtPosition(newPosition)) {
                this.position = newPosition;
                validPosition = true;
            }
        }
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is typically called when the snake eats the food.
     */
    public void consume() {
        // In a more complex implementation, this might trigger some animation
        // For now, we just reset the position, which will be handled by generate()
        this.position = new Position(-1, -1); // Mark as consumed
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Position object representing the food's location
     */
    public Position getPosition() {
        return new Position(position.x, position.y);
    }
    
    /**
     * Inner class representing a position in the game grid.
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
            return java.util.Objects.hash(x, y);
        }
    }
}