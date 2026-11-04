#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Constructs a new Rules instance.
 */
Rules::Rules() {
}

/**
 * @brief Checks if the snake has collided with the boundaries or itself.
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @return True if collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check collision with boundaries
    Position head_position = snake.GetHeadPosition();
    if (!map.IsValidPosition(head_position)) {
        return true;
    }
    
    // Check self collision
    if (snake.HasSelfCollision()) {
        return true;
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return True if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.IsPresent()) {
        return false;
    }
    
    Position snake_head = snake.GetHeadPosition();
    Position food_position = food.GetPosition();
    
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @param map Reference to the game map
 * @return True if game should continue, false if game over
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        return false;
    }
    
    // Check for food consumption
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Generate new food at a random position
        // For simplicity, placing at a fixed position (in a real game this would be random)
        // Here we just place it at a different location
        Position new_food_pos(5, 5);
        food.Generate(new_food_pos);
    }
    
    // In a real implementation, this function would also handle other game logic
    // such as checking win conditions, updating score, etc.
    
    return true;
}