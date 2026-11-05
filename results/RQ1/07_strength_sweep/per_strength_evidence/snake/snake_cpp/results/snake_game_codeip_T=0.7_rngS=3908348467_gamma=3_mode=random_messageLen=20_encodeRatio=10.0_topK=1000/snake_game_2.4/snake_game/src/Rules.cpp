#include "Rules.h"
#include <algorithm>

bool Rules::check_collision(const Position& head_position, const Map& map) const {
    // Check if head position is within map boundaries
    if (!map.is_valid_position(head_position)) {
        return true;
    }
    
    // In a more complex implementation, we would also check for self-collision
    // For now, we only check boundary collision
    return false;
}

bool Rules::check_food_consumption(const Position& snake_head, const Position& food_position) const {
    // Check if snake head position matches food position
    return (snake_head.first == food_position.first && 
            snake_head.second == food_position.second);
}

bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) const {
    // Get the snake's head position
    Position head_position = snake.get_head();
    
    // Check for collisions
    if (check_collision(head_position, map)) {
        return false; // Game over due to collision
    }
    
    // Check if food is consumed
    if (check_food_consumption(head_position, food.get_position())) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
        
        // Generate new food at a different position
        food.generate(map.get_width(), map.get_height());
    }
    
    // If no collision and no food consumption, game continues
    return true;
}