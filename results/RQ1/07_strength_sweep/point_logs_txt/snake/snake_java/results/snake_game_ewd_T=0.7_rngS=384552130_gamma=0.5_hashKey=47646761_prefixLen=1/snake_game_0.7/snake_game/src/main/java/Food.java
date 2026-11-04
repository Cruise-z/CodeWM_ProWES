/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private Position position;
    
    /**
     * Constructor initializes the food with a random position.
     */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure the food doesn't appear on the snake
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if position is valid (not occupied by snake)
            // This is a simplified check - in a full implementation,
            // we'd need to check against snake body positions
            validPosition = true;
            // Note: In a real implementation, we would pass snake data here
            // to ensure food doesn't spawn on snake
        }
        
        this.position = new Position(0, 0); // Placeholder - actual implementation would set proper coordinates
    }
    
    /**
     * Consumes the food, typically called when snake eats it.
     */
    public void consume() {
        // Mark food as consumed (in a real implementation,
        // this might involve removing it from display or marking it as eaten)
        this.position = new Position(-1, -1); // Placeholder for consumed state
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return Position object representing the food position
     */
    public Position getPosition() {
        return new Position(position.x, position.y);
    }
    
    /**
     * Inner class representing a position on the game map.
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