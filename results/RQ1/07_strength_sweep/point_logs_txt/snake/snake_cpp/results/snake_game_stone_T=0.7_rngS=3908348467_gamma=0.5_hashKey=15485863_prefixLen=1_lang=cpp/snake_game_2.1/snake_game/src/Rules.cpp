#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Food& food) const {
    Position snake_head = snake.GetHeadPosition();
    Position food_pos = food.GetPosition();
    return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
    Position head = snake.GetHeadPosition();
    std::vector<Position> body = snake.GetBody();
    
    // Skip the head when checking for self collision
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i].x == head.x && body[i].y == head.y) {
            return true;
        }
    }
    return false;
}

bool Rules::CheckWallCollision(const Snake& snake, const Map& map) const {
    Position head = snake.GetHeadPosition();
    return map.IsCollisionWithWall(head);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    return CheckCollision(snake, food);
}

void Rules::UpdateGameState(Snake& snake, Food& food, Map& map) const {
    // Move the snake
    snake.Move();
    
    // Check if food was consumed
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Generate new food
        food.Generate();
    }
    
    // Check for collisions
    if (CheckWallCollision(snake, map) || CheckSelfCollision(snake)) {
        // Game over logic would be handled by the calling function
        // For now, we just return
        return;
    }
}

bool Rules::IsGameOver(const Snake& snake, const Map& map) const {
    return CheckWallCollision(snake, map) || CheckSelfCollision(snake);
}