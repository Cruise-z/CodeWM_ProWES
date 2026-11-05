#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head_position = snake.GetPosition();
    
    // Check if head position is within map bounds
    return !map.IsInsideBounds(head_position);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // Get positions of snake head and food
    Position snake_head = snake.GetPosition();
    Position food_position = food.GetPosition();
    
    // Check if they are at the same position
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // In a more complex game, this might update score, level, etc.
    // For now, we'll just ensure the snake and food are in valid states
    
    // If food is consumed, we could potentially trigger food regeneration
    // But since this is a simple example, we'll leave that to the game loop
    
    // The snake's body might need updating based on growth or movement
    // This is handled by the Snake class itself
}