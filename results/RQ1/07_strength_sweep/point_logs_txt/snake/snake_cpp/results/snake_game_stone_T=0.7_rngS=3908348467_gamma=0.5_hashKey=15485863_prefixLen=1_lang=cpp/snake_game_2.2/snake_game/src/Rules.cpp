#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check for self collision and boundary collision
    return CheckSelfCollision(snake) || CheckBoundaryCollision(snake, map);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // Get snake's head position
    Position snake_head = snake.GetPosition();
    
    // Get food position
    Position food_pos = food.GetPosition();
    
    // Check if they are at the same position
    return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
    // This method could be extended to handle more complex game state updates
    // For now, it's a placeholder that does nothing
    // In a more complex game, this might update score, level, etc.
}

bool Rules::CheckSelfCollision(const Snake& snake) const {
    // Get the snake's head position
    Position head = snake.GetPosition();
    
    // Get the snake's body (excluding head)
    std::vector<Position> body = snake.GetBody();
    body.erase(body.begin());  // Remove head from body
    
    // Check if head position matches any body segment
    return std::find(body.begin(), body.end(), head) != body.end();
}

bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
    // Get snake's head position
    Position head = snake.GetPosition();
    
    // Check if head is within map bounds
    return !map.IsWithinBounds(head);
}