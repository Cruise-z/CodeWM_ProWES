#include "Rules.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules object.
 */
Rules::Rules() {
}

/**
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * @param snake Reference to the snake entity.
 * @param map Reference to the game map.
 * @return True if collision occurred, false otherwise.
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get snake head position
    Point head = snake.getPosition();
    
    // Check if head is out of bounds
    if (!map.isInBounds(head)) {
        return true;
    }
    
    // Check if head collides with body (skip the head itself)
    const std::vector<Point>& body = snake.getBody();
    for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
        if (body[i].x == head.x && body[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @return True if food was consumed, false otherwise.
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isAvailable()) {
        return false;
    }
    
    Point snakeHead = snake.getPosition();
    Point foodPosition = food.getPosition();
    
    return (snakeHead.x == foodPosition.x && snakeHead.y == foodPosition.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @param map Reference to the game map.
 */
void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // In a more complex implementation, this could handle:
    // - AI behavior for snake movement
    // - Score tracking
    // - Level progression
    // For now, it's a placeholder
    
    // Example of potential future expansion:
    // If snake ate food, increase score
    // If snake hits wall or self, end game
    // If time elapsed, increase difficulty
    
    // Currently, this function doesn't perform any operations
    // It's kept as an extension point for future game logic
}