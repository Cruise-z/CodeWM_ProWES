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
 * @brief Check if the snake has collided with itself or boundaries
 * @param snake The snake object to check
 * @param map The game map to check against
 * @return True if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check for boundary collision
    if (checkBoundaryCollision(snake, map)) {
        return true;
    }
    
    // Check for body collision
    if (checkBodyCollision(snake)) {
        return true;
    }
    
    return false;
}

/**
 * @brief Check if the snake has consumed the food
 * @param snake The snake object to check
 * @param food The food object to check
 * @return True if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    Position snakeHead = snake.getPosition();
    Position foodPos = food.getPosition();
    
    return (snakeHead.x == foodPos.x && snakeHead.y == foodPos.y);
}

/**
 * @brief Update the game state based on current conditions
 * @param snake Reference to the snake object to update
 * @param food Reference to the food object to update
 * @param map Reference to the game map
 * @return True if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // In a more complex game, this could handle scoring, level progression, etc.
    // For now, we just return true to indicate the game should continue
    return true;
}

/**
 * @brief Check if snake collides with its own body
 * @param snake The snake object to check
 * @return True if collision with body occurred, false otherwise
 */
bool Rules::checkBodyCollision(const Snake& snake) const {
    Position head = snake.getPosition();
    
    // Skip checking the head against itself
    for (size_t i = 1; i < snake.getLength(); ++i) {
        Position bodySegment = snake.getBodySegment(i);
        if (head.x == bodySegment.x && head.y == bodySegment.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if snake is out of map bounds
 * @param snake The snake object to check
 * @param map The game map to check against
 * @return True if snake is out of bounds, false otherwise
 */
bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    Position head = snake.getPosition();
    return !map.isInBounds(head);
}