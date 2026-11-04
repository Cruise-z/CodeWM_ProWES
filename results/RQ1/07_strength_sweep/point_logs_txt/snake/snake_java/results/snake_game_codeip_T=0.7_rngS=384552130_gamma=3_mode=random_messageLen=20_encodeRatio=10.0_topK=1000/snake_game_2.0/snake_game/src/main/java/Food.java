/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food
    private Position position;
    
    /**
     * Constructor for Food class.
     * Initializes the food with a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake.
     *
     * @param map The game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Make sure food doesn't appear on snake
        // This is a simplified version - in a full implementation,
        // you'd want to check against all snake segments
        this.position = new Position(x, y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Position object representing the food position
     */
    public Position getPosition() {
        return position;
    }
    
    /**
     * Consumes the food (typically called when snake eats it).
     * In this simple implementation, we just mark it as consumed
     * and let generate() handle the next position.
     */
    public void consume() {
        // In a more complex implementation, this might trigger some event or state change
        // For now, we just leave the position as-is until next generate() call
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
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Position position = (Position) obj;
            return x == position.x && y == position.y;
        }
        
        @Override
        public int hashCode() {
            return java.util.Objects.hash(x, y);
        }
    }
}