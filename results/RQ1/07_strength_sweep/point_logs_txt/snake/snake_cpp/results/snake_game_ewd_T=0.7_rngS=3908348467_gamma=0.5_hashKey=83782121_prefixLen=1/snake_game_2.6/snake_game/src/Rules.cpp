#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules with default settings.
 */
Rules::Rules() {
    // Default constructor - no additional initialization needed
}

/**
 * @brief Checks if the snake has collided with itself or the boundaries.
 * 
 * @param snake Reference to the snake entity to check for collisions.
 * @param map Reference to the game map to check boundary collisions.
 * @return True if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    std::vector<int> head_position = snake.get_head_position();
    if (map.is_boundary_collision(head_position)) {
        return true;
    }
    
    // Check self collision (skip the head as it's always at the front)
    std::vector<std::vector<int>> snake_body = snake.get_body();
    for (size_t i = 1; i < snake_body.size(); ++i) {  // Start from index 1 to skip head
        if (head_position[0] == snake_body[i][0] && 
            head_position[1] == snake_body[i][1]) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @return True if the snake's head position matches the food position, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_available()) {
        return false;
    }
    
    std::vector<int> head_position = snake.get_head_position();
    std::vector<int> food_position = food.get_position();
    
    return (head_position[0] == food_position[0] && 
            head_position[1] == food_position[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the logic for growing the snake when food is consumed
 * and checking for game over conditions.
 * 
 * @param snake Reference to the snake entity to potentially grow.
 * @param food Reference to the food entity to possibly consume.
 * @param map Reference to the game map for boundary checks.
 * @return True if the game should continue, false if game over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map, snake);
    }
    
    // Check for collisions
    if (check_collision(snake, map)) {
        return false;  // Game over
    }
    
    return true;  // Game continues
}