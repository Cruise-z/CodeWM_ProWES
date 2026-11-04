#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Food& food) const {
    // Check if snake collides with itself or goes out of bounds
    if (IsSnakeCollidingWithSelf(snake) || IsSnakeOutOfBounds(snake, map_)) {
        return true;
    }
    
    // Check if snake head collides with food
    return CheckFoodConsumption(snake, food);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // If food is already eaten, no consumption possible
    if (food.IsEaten()) {
        return false;
    }
    
    // Get snake head position
    Position snake_head = snake.GetPosition();
    
    // Get food position
    Position food_pos = food.GetPosition();
    
    // Check if positions match
    return snake_head == food_pos;
}

bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions
    if (IsSnakeCollidingWithSelf(snake) || IsSnakeOutOfBounds(snake, map)) {
        return false;  // Game over
    }
    
    // Check if food is consumed
    if (CheckFoodConsumption(snake, food)) {
        snake.Grow();  // Grow the snake
        food.Generate();  // Generate new food
    }
    
    // Move the snake
    // Note: In a real implementation, we might want to pass the direction
    // from the game loop, but for now, we'll assume it moves automatically
    // or is controlled externally
    
    return true;  // Game continues
}

bool Rules::IsSnakeCollidingWithSelf(const Snake& snake) const {
    return snake.IsCollidingWithSelf();
}

bool Rules::IsSnakeOutOfBounds(const Snake& snake, const Map& map) const {
    Position head = snake.GetPosition();
    return !map.IsValidPosition(head);
}