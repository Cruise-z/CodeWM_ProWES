#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
}

/**
 * @brief Check if snake has collided with boundaries or itself
 * @param snake The snake to check
 * @param map The game map
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get snake head position
    Position head_pos = snake.getPosition();
    
    // Check boundary collision
    if (!map.isInBounds(head_pos)) {
        return true;
    }
    
    // Check self collision (skip head segment)
    for (size_t i = 1; i < snake.getLength(); ++i) {
        if (snake.getPosition() == head_pos) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if snake has consumed food
 * @param snake The snake to check
 * @param food The food to check
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    return isSnakeAtFood(snake, food);
}

/**
 * @brief Update game state based on current conditions
 * @param snake The snake in the game
 * @param food The food in the game
 * @param map The game map
 */
void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // This method can be extended to include more complex game state logic
    // For now, it's a placeholder for future enhancements
}

/**
 * @brief Helper method to check if snake head is at food position
 * @param snake The snake to check
 * @param food The food to check
 * @return true if snake head is at food position, false otherwise
 */
bool Rules::isSnakeAtFood(const Snake& snake, const Food& food) const {
    return snake.getPosition() == food.getPosition();
}