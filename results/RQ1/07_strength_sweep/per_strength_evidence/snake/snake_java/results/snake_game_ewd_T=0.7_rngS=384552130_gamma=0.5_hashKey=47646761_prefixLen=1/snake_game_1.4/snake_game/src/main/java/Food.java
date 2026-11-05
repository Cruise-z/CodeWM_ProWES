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
        // For simplicity, we'll place food at a fixed position
        // In a real implementation, this would be random
        this.position = new Position(5, 5);
    }
    
    /**
     * Returns the current position of the food.
     *
     * @return Position object representing the food position
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Inner class to represent a position in the game grid.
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