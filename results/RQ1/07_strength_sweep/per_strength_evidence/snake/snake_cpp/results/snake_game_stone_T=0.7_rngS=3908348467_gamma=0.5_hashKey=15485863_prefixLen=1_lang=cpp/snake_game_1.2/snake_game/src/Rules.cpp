#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head = snake.GetHead();
    
    // Check if head is out of bounds
    if (!map.IsValidPosition(head)) {
        return true;
    }
    
    // Check if snake collides with itself
    if (snake.IsSelfColliding()) {
        return true;
    }
    
    return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Position& food_position) const {
    Position head = snake.GetHead();
    return (head.x == food_position.x && head.y == food_position.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // This method could be used to update score, level, etc.
    // Currently, it does nothing but could be extended in the future
}