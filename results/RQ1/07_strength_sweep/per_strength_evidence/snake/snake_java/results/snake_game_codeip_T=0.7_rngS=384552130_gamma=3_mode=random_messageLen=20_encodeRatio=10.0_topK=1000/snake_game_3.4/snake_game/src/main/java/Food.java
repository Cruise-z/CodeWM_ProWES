/**
 * Food class represents the food entity in the game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food on the game map
    private Position position;
    
    /**
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied by the snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Create a temporary position object
            Position newPosition = new Position(x, y);
            
            // Check if this position is valid (not occupied by snake)
            validPosition = isPositionValid(newPosition, map);
            
            // If valid, set the food position
            if (validPosition) {
                this.position = newPosition;
            }
        }
    }
    
    /**
     * Checks if a given position is valid for placing food.
     * A position is valid if it's not occupied by any part of the snake.
     *
     * @param position The position to check
     * @param map The game map containing snake information
     * @return true if position is valid, false otherwise
     */
    private boolean isPositionValid(Position position, Map map) {
        // Get the snake body
        java.util.List<Position> snakeBody = map.getSnake().getBody();
        
        // Check if any part of the snake occupies this position
        for (Position segment : snakeBody) {
            if (segment.equals(position)) {
                return false;
            }
        }
        
        // Position is valid if no snake segment occupies it
        return true;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Position of the food
     */
    public Position getPosition() {
        return this.position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * In this simple implementation, we just mark the food as consumed
     * by setting its position to null.
     * Note: This method is not currently used in the Game.update() method
     * but is kept for potential future expansion.
     */
    public void consume() {
        this.position = null;
    }
}