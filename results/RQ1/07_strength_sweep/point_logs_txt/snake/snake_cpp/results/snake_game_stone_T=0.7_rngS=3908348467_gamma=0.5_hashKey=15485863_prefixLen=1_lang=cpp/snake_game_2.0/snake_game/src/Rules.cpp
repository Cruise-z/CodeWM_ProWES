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
    
    // Check if head collides with any body segment (skip the head itself)
    for (size_t i = 1; i < body.size(); ++i) {
        if (head.x == body[i].x && head.y == body[i].y) {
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
    
    // Check if food is consumed
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Generate new food
        food.Generate();
    }
    
    // Check for collisions
    if (CheckSelfCollision(snake) || CheckWallCollision(snake, map)) {
        // In a more complex implementation, this would trigger game over logic
        // For now, we just return as the game loop handles the termination
        return;
    }
}

bool Rules::IsGameOver(const Snake& snake, const Map& map) const {
    return CheckSelfCollision(snake) || CheckWallCollision(snake, map);
}