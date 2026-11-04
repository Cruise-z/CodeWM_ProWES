#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    auto head_pos = snake.GetHeadPosition();
    if (!map.IsWithinBounds(head_pos.first, head_pos.second)) {
        return true;
    }
    
    // Check if snake head collides with its own body
    auto body = snake.GetBody();
    // Skip the head (index 0) when checking for body collisions
    for (size_t i = 1; i < body.size(); ++i) {
        if (PositionsEqual(head_pos, body[i])) {
            return true;
        }
    }
    
    return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.IsAvailable()) {
        return false;
    }
    
    auto snake_head = snake.GetHeadPosition();
    auto food_pos = food.GetPosition();
    
    return PositionsEqual(snake_head, food_pos);
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // In a real implementation, this might handle scoring, level progression, etc.
    // For now, just return true to indicate game should continue
    return true;
}

bool Rules::PositionsEqual(const std::pair<int, int>& pos1, const std::pair<int, int>& pos2) const {
    return (pos1.first == pos2.first && pos1.second == pos2.second);
}