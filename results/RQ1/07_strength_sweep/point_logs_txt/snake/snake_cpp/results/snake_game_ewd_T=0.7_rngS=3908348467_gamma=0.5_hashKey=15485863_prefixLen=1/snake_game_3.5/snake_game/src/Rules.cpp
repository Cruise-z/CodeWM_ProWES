#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // No initialization required for this implementation
}

/**
 * @brief Check for collisions between snake and boundaries/walls
 * 
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head = snake.getPosition();
    
    // Check if head is outside map boundaries
    if (!map.isInBounds(head.x, head.y)) {
        return true;
    }
    
    // Check if snake collides with itself (head hitting body)
    auto body = snake.getBody();
    // Skip the first element (head) as we're comparing head with body segments
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i].x == head.x && body[i].y == head.y) {
            return true;
        }
    }
    
    // No collision detected
    return false;
}

/**
 * @brief Check if snake has consumed food
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get snake head position
    Position head = snake.getPosition();
    
    // Get food position
    auto food_pos = food.getPosition();
    
    // Check if snake head is at the same position as food
    return (head.x == food_pos.first && head.y == food_pos.second);
}

/**
 * @brief Update game state based on current conditions
 * 
 * This method handles the state transitions in the game such as
 * growing the snake when food is consumed or ending the game when
 * collision occurs.
 * 
 * @param snake Reference to the snake object to potentially grow
 * @param food Reference to the food object to potentially consume
 * @param map Reference to the game map
 * @return true if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false; // Game over due to collision
    }
    
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
    }
    
    // Game continues
    return true;
}