/**
 * Food represents the item that the snake can consume to grow and increase score.
 * It handles generation of food at random positions on the map and consumption
 * when the snake head occupies the same position.
 */
public class Food {
    // Current position of the food
    private Position position;
    
    /**
     * Generates food at a random position on the map that does not collide with the snake.
     * 
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a full implementation, this would find a random valid position
        this.position = new Position(5, 5);
    }
    
    /**
     * Consumes the food by moving it to a new position.
     * This method is called when the snake eats the food.
     * 
     * @param map The game map used to determine valid positions
     */
    public void consume(Map map) {
        // Simply generate new food position
        generate(map);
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
     * Simple class to represent a position on the game grid.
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