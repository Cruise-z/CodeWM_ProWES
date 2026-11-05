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
    // Skip the head (index 0) as it's always at the same position as the head
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i].x == head.x && body[i].y == head.y) {
            return true;
        }
    }
    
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
    if (head.x == food_pos.first && head.y == food_pos.second) {
        return true;
    }
    
    return false;
}

/**
 * @brief Update game state based on current conditions
 * 
 * This method handles the game state transitions such as updating
 * score, checking win/lose conditions, etc.
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @param map Reference to the game map
 * @return true if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions (boundary or self-collision)
    if (checkCollision(snake, map)) {
        return false; // Game over due to collision
    }
    
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(snake, map.getWidth(), map.getHeight());
    }
    
    // If we reach here, game continues
    return true;
}