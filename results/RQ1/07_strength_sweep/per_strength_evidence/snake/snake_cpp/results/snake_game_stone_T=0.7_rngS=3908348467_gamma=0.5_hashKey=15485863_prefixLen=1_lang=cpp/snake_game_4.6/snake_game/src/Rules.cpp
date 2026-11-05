#include "Rules.h"

/**
 * @brief Constructs a new Rules object.
 */
Rules::Rules() {
    // No initialization required for this implementation
}

/**
 * @brief Checks if the snake collides with the map boundaries.
 * @param snake Reference to the Snake object.
 * @param map Reference to the Map object.
 * @return True if collision with boundaries occurs, false otherwise.
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    return !map.isInBounds(snake.getPosition());
}

/**
 * @brief Checks if the snake has consumed the food.
 * @param snake Reference to the Snake object.
 * @param food Reference to the Food object.
 * @return True if snake head position matches food position, false otherwise.
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    return snake.getPosition() == food.getPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * @param snake Reference to the Snake object.
 * @param food Reference to the Food object.
 * @param map Reference to the Map object.
 * @return True if game should continue, false if game over.
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // In a more complex implementation, this could check for game win conditions,
    // score updates, or other game state changes
    // For now, we simply return true to indicate the game should continue
    return true;
}