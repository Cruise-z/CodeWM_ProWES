#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    if (snake.IsOutOfBounds(map)) {
        return true;
    }
    
    // Check if snake collides with itself
    if (snake.IsCollidingWithSelf()) {
        return true;
    }
    
    return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    Position head_position = snake.GetHeadPosition();
    return food.IsAtPosition(head_position);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        // Game over logic would be handled by the caller
        return;
    }
    
    // Check for food consumption
    if (CheckFoodConsumption(snake, food)) {
        snake.Grow();
        food.Consume();
    }
}