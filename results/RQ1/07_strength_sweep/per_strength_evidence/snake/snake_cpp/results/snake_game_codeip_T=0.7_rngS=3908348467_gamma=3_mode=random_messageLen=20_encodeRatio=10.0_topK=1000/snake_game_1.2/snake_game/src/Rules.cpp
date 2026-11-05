#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of map bounds
    Position head = snake.get_position();
    if (!map.is_valid_position(head)) {
        return true;
    }
    
    // Check if snake collides with itself
    return snake.check_self_collision();
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    Position snake_head = snake.get_position();
    Position food_position = food.get_position();
    
    // Check if snake head is at the same position as food
    return snake_head == food_position;
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // This method could be extended to handle more complex game state updates
    // For now, it serves as a placeholder for potential future extensions
    
    // Example of potential future logic:
    // - Update score
    // - Handle level progression
    // - Manage game speed changes
    // - Update high scores
    
    // Currently does nothing, but provides a hook for future expansion
}