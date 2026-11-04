#include "Rules.h"

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head = snake.GetPosition();
    
    // Check if head is outside map bounds
    if (!map.IsWithinBounds(head)) {
        return true;
    }
    
    // Check if snake collides with itself
    return IsSelfCollision(snake);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // Get snake's head position and food position
    Position snake_head = snake.GetPosition();
    Position food_position = food.GetPosition();
    
    // Check if they are at the same position
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, Map& map) const {
    // In a more complex game, this might handle more sophisticated state updates
    // For now, we'll just check if food was consumed and handle accordingly
    
    // This method could be extended to handle more complex game logic
    // such as scoring, speed changes, etc.
}

bool Rules::IsSelfCollision(const Snake& snake) const {
    return snake.IsCollidingWithSelf();
}