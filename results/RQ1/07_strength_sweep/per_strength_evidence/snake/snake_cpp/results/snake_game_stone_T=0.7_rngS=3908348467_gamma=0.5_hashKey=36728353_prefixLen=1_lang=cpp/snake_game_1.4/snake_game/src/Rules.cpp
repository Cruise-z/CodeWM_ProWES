#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    Position head = snake.getPosition();
    if (!map.isValidPosition(head)) {
        return true;
    }
    
    // Check self collision
    return checkSelfCollision(snake);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    Position snake_head = snake.getPosition();
    Position food_pos = food.getPosition();
    
    return snake_head == food_pos;
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // This method could be used to update any game state variables
    // For now, it's a placeholder that does nothing
    // In a more complex game, this might update scores, levels, etc.
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    Position head = snake.getPosition();
    std::vector<Position> body = snake.getBody();
    
    // Check if head collides with any body segment (skip the head itself)
    for (size_t i = 1; i < body.size(); ++i) {
        if (head == body[i]) {
            return true;
        }
    }
    
    return false;
}