#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {}

/**
 * @brief Check if the snake has collided with itself or boundaries
 * 
 * This method determines if the snake's head position is either
 * outside the map boundaries or collides with any part of its own body.
 * 
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @return True if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head = snake.getPosition();
    
    // Check if head is outside map boundaries
    if (!map.isInBounds(head.x, head.y)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding head itself)
    std::vector<Position> body = snake.getBody();
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i].x == head.x && body[i].y == head.y) {
            return true;
        }
    }
    
    // No collision detected
    return false;
}

/**
 * @brief Check if the snake has consumed the food
 * 
 * This method determines if the snake's head is at the same position
 * as the food, indicating consumption.
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return True if food is consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get positions of snake head and food
    Position snake_head = snake.getPosition();
    std::pair<int, int> food_pos = food.getPosition();
    
    // Check if they are at the same position
    return (snake_head.x == food_pos.first && snake_head.y == food_pos.second);
}

/**
 * @brief Update the game state based on current conditions
 * 
 * This method handles the state transitions in the game such as
 * growing the snake when food is consumed, or ending the game when
 * a collision occurs.
 * 
 * @param snake Reference to the snake object to potentially grow
 * @param food Reference to the food object to potentially consume
 * @param map Reference to the game map
 * @param game_over Reference to a boolean flag indicating game over state
 * @return True if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions
    if (checkCollision(snake, map)) {
        game_over = true;
        return false;
    }
    
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(snake, map.getWidth(), map.getHeight());
    }
    
    // Game continues
    return true;
}