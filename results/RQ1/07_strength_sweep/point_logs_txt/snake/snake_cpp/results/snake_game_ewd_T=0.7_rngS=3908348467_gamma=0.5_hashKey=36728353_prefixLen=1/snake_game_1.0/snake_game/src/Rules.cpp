#include "Rules.h"
#include <algorithm>

Rules::Rules() : is_running_(true) {}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_position = snake.getHeadPosition();
    
    // Check if head is out of bounds
    if (!map.isInBounds(head_position)) {
        return true;
    }
    
    // Check if snake collides with itself
    auto positions = snake.getPositions();
    // Remove the head position since we're checking for collision with body segments
    positions.erase(positions.begin());
    
    // Check if head position matches any body segment
    return std::find(positions.begin(), positions.end(), head_position) != positions.end();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is present and snake head is at the same position as food
    if (!food.isPresent()) {
        return false;
    }
    
    auto snake_head = snake.getHeadPosition();
    auto food_position = food.getPosition();
    
    return snake_head == food_position;
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // This method is currently a placeholder for future game state updates
    // In a more complex implementation, this could handle scoring, level progression, etc.
    
    // For now, we just ensure the game continues running
    if (!is_running_) {
        return;
    }
    
    // If food was consumed, the food object would have been updated by the caller
    // This function primarily handles state transitions related to game rules
}