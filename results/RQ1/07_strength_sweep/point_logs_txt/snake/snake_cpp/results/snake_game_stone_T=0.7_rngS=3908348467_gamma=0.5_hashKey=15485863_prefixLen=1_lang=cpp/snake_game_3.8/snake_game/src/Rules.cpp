#include "Rules.h"

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake collides with itself
    if (snake.checkSelfCollision()) {
        return true;
    }
    
    // Check if snake hits the boundary
    if (!map.isInBounds(snake.getPosition())) {
        return true;
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake's head is at the same position as food
    return isSnakeAtFoodPosition(snake, food);
}

void Rules::updateGameState(Snake& snake, Food& food, Map& map, bool& game_over, int& score) const {
    // This function updates the game state based on current conditions
    // In a more complete implementation, this would handle things like:
    // - Updating scores
    // - Checking win conditions
    // - Managing game timers
    // For now, we'll just ensure the parameters are properly passed
    (void)snake;
    (void)food;
    (void)map;
    (void)game_over;
    (void)score;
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
    // Delegate to the snake's own collision check
    return snake.checkSelfCollision();
}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is within map bounds
    return !map.isInBounds(snake.getPosition());
}