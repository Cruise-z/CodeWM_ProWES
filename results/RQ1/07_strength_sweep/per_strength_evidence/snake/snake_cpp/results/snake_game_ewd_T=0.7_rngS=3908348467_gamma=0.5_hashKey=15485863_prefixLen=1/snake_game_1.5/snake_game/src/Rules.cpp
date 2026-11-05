#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules with default settings.
 */
Rules::Rules() {
    // No initialization required for this implementation
}

/**
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map to check against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head = snake.GetHeadPosition();
    
    // Check if head is outside map boundaries
    if (!map.IsWithinBounds(head.first, head.second)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    const std::vector<Position>& body = snake.body_;  // Accessing private member directly for simplicity
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake entity.
 * @param food The food entity.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is not consumed yet
    if (food.IsConsumed()) {
        return false;
    }
    
    // Get snake head position and food position
    Position head = snake.GetHeadPosition();
    Position food_pos = food.GetPosition();
    
    // Check if they are at the same position
    return head == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method orchestrates the application of game rules,
 * including collision checks and food consumption handling.
 * 
 * @param snake The snake entity.
 * @param food The food entity.
 * @param map The game map.
 */
void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // First check for collision
    if (CheckCollision(snake, map)) {
        // Collision detected, game over logic would go here
        // For now, we just return as the game loop handles this
        return;
    }
    
    // Then check for food consumption
    if (CheckFoodConsumption(snake, food)) {
        // Consume the food
        food.Consume();
        
        // Grow the snake
        snake.Grow();
    }
}