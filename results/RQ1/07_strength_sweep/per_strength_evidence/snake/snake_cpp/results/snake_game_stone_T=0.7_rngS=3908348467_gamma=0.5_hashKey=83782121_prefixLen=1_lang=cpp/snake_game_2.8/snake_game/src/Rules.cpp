#include "Rules.h"
#include "Snake.h"
#include "Map.h"

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // No initialization needed for current implementation
}

/**
 * @brief Check if the snake collides with walls or itself
 * 
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @param newX New x position to check
 * @param newY New y position to check
 * @return true if collision occurs
 * @return false if no collision
 */
bool Rules::checkCollision(const Snake& snake, const Map& map, int newX, int newY) const {
    // Check if new position is within map boundaries
    if (!map.isValidPosition(newX, newY)) {
        return true;
    }
    
    // For simplicity, we're not implementing self-collision checking
    // In a full implementation, this would check if the new position
    // intersects with any part of the snake's body
    return false;
}

/**
 * @brief Check if snake has consumed food at current position
 * 
 * @param snake Reference to the snake object
 * @param foodX X coordinate of food
 * @param foodY Y coordinate of food
 * @return true if snake head is at food position
 * @return false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, int foodX, int foodY) const {
    return (snake.getX() == foodX && snake.getY() == foodY);
}

/**
 * @brief Update game state based on current conditions
 * 
 * @param snake Reference to the snake object
 * @param foodX X coordinate of food
 * @param foodY Y coordinate of food
 * @param hasEaten Reference to boolean indicating if food was eaten
 * @return true if game should continue
 * @return false if game over
 */
bool Rules::updateGameState(Snake& snake, int foodX, int foodY, bool& hasEaten) const {
    // In a more complex implementation, this could check for win conditions
    // or other game state changes. For now, just return true to continue.
    return true;
}