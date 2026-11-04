#include "Rules.h"

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the head position of the snake
    Position head = snake.getHeadPosition();
    
    // Check if head position is outside map boundaries
    if (!map.isValidPosition(head.x, head.y)) {
        return true;
    }
    
    // Check if snake collides with itself
    return checkSelfCollision(snake);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get the head position of the snake
    Position head = snake.getHeadPosition();
    
    // Get the position of the food
    Position foodPos = food.getPosition();
    
    // Check if snake head is at the same position as food
    return (head.x == foodPos.x && head.y == foodPos.y);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // This method can be extended to handle more complex game state updates
    // For now, it's a placeholder that can be expanded
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    Position head = snake.getHeadPosition();
    
    // Iterate through the snake body segments (excluding head)
    for (size_t i = 1; i < snake.getLength(); ++i) {
        Position segment = snake.getBodySegment(i);
        if (head.x == segment.x && head.y == segment.y) {
            return true;
        }
    }
    
    return false;
}