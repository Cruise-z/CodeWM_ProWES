#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {
}

/**
 * @brief Checks if the snake has collided with the boundaries or itself.
 * 
 * Determines if the snake's head position is outside the map boundaries
 * or intersects with any of its body segments.
 * 
 * @param snake Reference to the snake entity to check.
 * @param map Reference to the game map to check boundaries.
 * @return True if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    const auto head_position = snake.get_head_position();
    if (map.is_boundary_collision(head_position)) {
        return true;
    }
    
    // Check self collision
    if (snake.check_self_collision()) {
        return true;
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @return True if the snake has eaten the food, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_active()) {
        return false;
    }
    
    const auto head_position = snake.get_head_position();
    const auto food_position = food.get_position();
    
    return (head_position[0] == food_position[0] && 
            head_position[1] == food_position[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies the rules to determine what happens next in the game.
 * This includes checking for collisions, food consumption, and updating
 * the score or game over status accordingly.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @param map Reference to the game map.
 * @param game_over Reference to a boolean flag indicating if the game is over.
 * @param score Reference to an integer representing the current score.
 */
void Rules::update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over, int& score) const {
    // Check for collisions
    if (check_collision(snake, map)) {
        game_over = true;
        return;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Increase score
        score += POINTS_PER_FOOD;
        
        // Consume the food
        food.consume();
    }
}