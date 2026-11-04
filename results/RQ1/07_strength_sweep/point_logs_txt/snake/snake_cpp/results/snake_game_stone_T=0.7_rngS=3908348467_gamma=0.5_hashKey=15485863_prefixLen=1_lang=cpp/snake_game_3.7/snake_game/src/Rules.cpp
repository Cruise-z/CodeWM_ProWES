#include "Rules.h"
#include <algorithm>

Rules::Rules()
    : game_over_(false) {
}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    const Position& head = snake.getPosition();
    
    // Check if head is out of bounds
    if (!map.isInBounds(head)) {
        return true;
    }
    
    // Check if snake collides with itself
    // Get all body segments except the head
    const std::vector<Position>& body = snake.getBody();
    
    // Iterate through body segments to check for collision
    for (size_t i = 1; i < body.size(); ++i) {  // Start from 1 to skip head
        if (body[i].x == head.x && body[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get snake head position
    const Position& head = snake.getPosition();
    
    // Get food position
    const Position& food_pos = food.getPosition();
    
    // Check if they occupy the same position
    return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // In a more complex game, this might update score, level, etc.
    // For now, we just check if game should end
    
    // Check for collision (game over condition)
    if (checkCollision(snake, map)) {
        game_over_ = true;
    }
    
    // In a real implementation, we might also:
    // - Update score
    // - Increase difficulty
    // - Handle other game events
}