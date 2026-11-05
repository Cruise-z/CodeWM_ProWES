#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    Point head = snake.getHeadPosition();
    if (!map.isWithinBounds(std::make_pair(head.x, head.y))) {
        return true;
    }
    
    // Check self collision
    return checkSelfCollision(snake);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    Point head = snake.getHeadPosition();
    auto food_pos = food.getPosition();
    
    // Compare head position with food position
    return (head.x == food_pos.first && head.y == food_pos.second);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // This method could be used to update game state variables
    // For now, it's a placeholder that might be extended in future
    // to handle scoring, level progression, etc.
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    const auto& body = snake.getBody();
    
    // Get the head position
    Point head = snake.getHeadPosition();
    
    // Check if head collides with any body segment (excluding the head itself)
    // We start from index 1 since body_[0] is the head
    for (size_t i = 1; i < body.size(); ++i) {
        if (head == body[i]) {
            return true;
        }
    }
    
    return false;
}