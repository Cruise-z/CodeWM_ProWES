#include "Rules.h"
#include <algorithm>

const int Rules::kMaxMoves_ = 1000;

Rules::Rules() {}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    Point head_position = snake.getHeadPosition();
    return !map.isInBounds(head_position);
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    return snake.collidesWithSelf();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.exists()) {
        return false;
    }
    
    Point snake_head = snake.getHeadPosition();
    Point food_position = food.getPosition();
    
    return snake_head == food_position;
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for boundary collision
    if (checkBoundaryCollision(snake, map)) {
        return false;
    }
    
    // Check for self collision
    if (checkSelfCollision(snake)) {
        return false;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
        // Generate new food after consumption
        // Note: In a real implementation, we might want to pass the snake positions
        // to avoid placing food on top of the snake
        food.generate(map.getWidth(), map.getHeight(), snake.getPositions());
    }
    
    return true;
}