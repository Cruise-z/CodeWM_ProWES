#include "Rules.h"
#include <algorithm>

Rules::Rules()
    : rules_() {
}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get snake head position
    Position head = snake.getPosition();
    
    // Check if head is out of bounds
    if (!map.isWithinBounds(head)) {
        return true;
    }
    
    // Check if snake collides with itself
    return checkSelfCollision(snake);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Position& food_position) const {
    // Check if snake head is at the same position as food
    Position head = snake.getPosition();
    return (head.x == food_position.x && head.y == food_position.y);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // This method could be used to update game state variables
    // For now, it's a placeholder that does nothing
    // In a more complex implementation, this might update scores, levels, etc.
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    Position head = snake.getPosition();
    std::vector<Position> body = snake.getBody();
    
    // Skip the head (first element) when checking for self collision
    // Start from the second element (index 1) to avoid comparing head with itself
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i].x == head.x && body[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}