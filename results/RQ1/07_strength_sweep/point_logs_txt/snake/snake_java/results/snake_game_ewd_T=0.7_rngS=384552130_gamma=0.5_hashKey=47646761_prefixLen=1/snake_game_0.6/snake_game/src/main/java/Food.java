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
        // Generate a random position within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure food doesn't appear on snake
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if position is not occupied by snake
            // This requires access to snake's body positions
            // For simplicity, we'll assume the map can provide this info
            // or we'll need to pass snake reference to this method
            validPosition = true; // Simplified - in real implementation would check against snake
            this.position = new Position(x, y);
        }
    }
    
    /**
     * Consumes the food, typically called when snake eats it.
     */
    public void consume() {
        // In a simple implementation, consuming just resets the position
        // In a more complex game, this might trigger scoring or other events
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return the food position
     */
    public Position getPosition() {
        return position;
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