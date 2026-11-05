#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check if snake collides with itself
    if (snake.IsSelfColliding()) {
        return true;
    }
    
    // Check if snake hits the boundary
    const Position& head = snake.GetHead();
    return IsOutOfBounds(head, map);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    const Position& head = snake.GetHead();
    const Position& food_pos = food.GetPosition();
    
    return head.x == food_pos.x && head.y == food_pos.y;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        return false;  // Game over
    }
    
    // Check if food is consumed
    if (CheckFoodConsumption(snake, food)) {
        snake.Grow();
        food.Generate();
    }
    
    return true;  // Game continues
}

bool Rules::IsOutOfBounds(const Position& position, const Map& map) const {
    return !map.IsValidPosition(position);
}

bool Rules::IsSelfCollision(const Snake& snake) const {
    return snake.IsSelfColliding();
}