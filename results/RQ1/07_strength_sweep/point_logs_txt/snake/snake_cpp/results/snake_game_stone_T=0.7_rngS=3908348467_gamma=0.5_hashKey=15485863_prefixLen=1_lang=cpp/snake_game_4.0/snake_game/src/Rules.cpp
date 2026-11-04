#include "Rules.h"

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake collides with itself
    if (snake.checkSelfCollision()) {
        return true;
    }
    
    // Check if snake hits the boundary
    if (checkBoundaryCollision(snake, map)) {
        return true;
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake's head is at the same position as food
    return isSnakeAtFoodPosition(snake, food);
}

void Rules::updateGameState(Snake& snake, Food& food, Map& map, bool& game_over, int& score) const {
    // This method could be extended to handle more complex game state updates
    // For now, it's a placeholder that might be used for future enhancements
}

bool Rules::isSnakeAtFoodPosition(const Snake& snake, const Food& food) const {
    // Get snake's head position
    Position snakeHead = snake.getPosition();
    
    // Get food position
    Position foodPos = food.getPosition();
    
    // Check if they match
    return (snakeHead.x == foodPos.x && snakeHead.y == foodPos.y);
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    return snake.checkSelfCollision();
}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    // Get snake's head position
    Position head = snake.getPosition();
    
    // Check if head is within map bounds
    return !map.isInBounds(head);
}