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
 * 
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @return true if collision occurred
 * @return false if no collision
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check for self collision
    if (isSelfCollision(snake)) {
        return true;
    }
    
    // Check for boundary collision
    if (isBoundaryCollision(snake, map)) {
        return true;
    }
    
    return false;
}

/**
 * @brief Check if the snake has consumed the food
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food was consumed
 * @return false if food was not consumed
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head position matches food position
    return (snake.getPosition() == food.getPosition());
}

/**
 * @brief Update game state based on current conditions
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @param map Reference to the game map
 * @return true if game should continue
 * @return false if game should end
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false;  // Game ends on collision
    }
    
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.generate();
    }
    
    // Game continues
    return true;
}

/**
 * @brief Check if snake has collided with itself
 * 
 * @param snake Reference to the snake object
 * @return true if self collision occurred
 * @return false if no self collision
 */
bool Rules::isSelfCollision(const Snake& snake) const {
    std::pair<int, int> head = snake.getPosition();
    
    // Check if head position matches any body segment
    for (size_t i = 1; i < snake.getLength(); ++i) {
        if (head == snake.getBodySegment(i)) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if snake has collided with map boundaries
 * 
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @return true if boundary collision occurred
 * @return false if no boundary collision
 */
bool Rules::isBoundaryCollision(const Snake& snake, const Map& map) const {
    return !map.isInBounds(snake.getPosition());
}