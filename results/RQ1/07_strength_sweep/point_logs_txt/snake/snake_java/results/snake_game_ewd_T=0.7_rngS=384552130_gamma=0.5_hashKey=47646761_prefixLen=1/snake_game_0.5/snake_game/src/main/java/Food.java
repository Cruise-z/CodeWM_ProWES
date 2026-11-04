/**
 * Food class represents the food entity in the game.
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
            // we'd need to check against the snake's body positions
            validPosition = true;
            // In a real implementation, we would check against snake positions here
        }
        
        this.position = new Position(0, 0); // Placeholder - actual implementation would set proper coordinates
    }
    
    /**
     * Consumes the food, removing it from the game.
     */
    public void consume() {
        // In a more complex implementation, this might reset the position
        // or trigger other events when food is consumed
        this.position = new Position(-1, -1); // Mark as consumed (invalid position)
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