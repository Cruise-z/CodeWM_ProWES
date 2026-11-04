/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food
    private Position position;
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position that is not occupied by the snake
        // For simplicity, we'll just generate a random position within the map bounds
        // In a more complex implementation, we'd ensure it doesn't overlap with snake
        
        // Assuming map has width and height methods
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Generate random coordinates
        int x = (int) (Math.random() * maxX);
        int y = (int) (Math.random() * maxY);
        
        // Set the food position
        this.position = new Position(x, y);
    }
    
    /**
     * Consumes the food, typically called when snake eats it.
     */
    public void consume() {
        // In a simple implementation, consuming just sets position to null or invalid
        // In a more complex implementation, we might need to handle cleanup
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return the food position
     */
    public Position getPosition() {
        return this.position;
    }
    
    /**
     * Represents a position in the game grid.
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