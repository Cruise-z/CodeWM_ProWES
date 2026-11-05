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
 * @brief Check if the snake has collided with itself or the map boundaries
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    if (checkBoundaryCollision(snake, map)) {
        return true;
    }
    
    // Check body collision
    if (checkBodyCollision(snake)) {
        return true;
    }
    
    return false;
}

/**
 * @brief Check if the snake has consumed the food
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head is at the same position as food
    return (snake.getPosition().x == food.getPosition().x && 
            snake.getPosition().y == food.getPosition().y);
}

/**
 * @brief Update the game state based on current conditions
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @param map Reference to the game map
 * @return true if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // In a more complex game, this could handle scoring, level progression, etc.
    // For now, we just return true to continue the game
    return true;
}

/**
 * @brief Check if snake collides with its own body
 * @param snake Reference to the snake object
 * @return true if collision with body occurred, false otherwise
 */
bool Rules::checkBodyCollision(const Snake& snake) const {
    Position head = snake.getPosition();
    
    // Check if head position matches any body segment
    for (const auto& segment : snake.getBody()) {
        if (head.x == segment.x && head.y == segment.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if snake is out of map bounds
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @return true if snake is out of bounds, false otherwise
 */
bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    return !map.isInBounds(snake.getPosition());
}