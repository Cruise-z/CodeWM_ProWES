#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    Position head = snake.GetHead();
    if (!map.IsInside(head)) {
        return true;
    }
    
    // Check if snake collides with itself
    if (snake.CheckSelfCollision()) {
        return true;
    }
    
    // In a more complex game, we might check for collisions with obstacles
    // For now, we assume no additional obstacles
    
    return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    Position snake_head = snake.GetHead();
    Position food_position = food.GetPosition();
    
    // Check if snake head position matches food position
    return snake_head == food_position;
}

void Rules::UpdateGameState(Snake& snake, Food& food, Map& map) const {
    // Move the snake
    snake.Move();
    
    // Check if food needs to be regenerated
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Generate new food
        food.Generate(map);
    }
}