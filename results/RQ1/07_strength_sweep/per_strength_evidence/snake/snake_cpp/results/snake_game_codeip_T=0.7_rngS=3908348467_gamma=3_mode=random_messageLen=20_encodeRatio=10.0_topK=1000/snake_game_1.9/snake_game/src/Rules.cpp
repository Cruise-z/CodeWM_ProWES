#include "Rules.h"
#include <algorithm>

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    Position head = snake.getHeadPosition();
    return !map.isWithinBounds(head);
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    return snake.collidesWithSelf();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isActive()) {
        return false;
    }
    
    Position head = snake.getHeadPosition();
    Position food_pos = food.getPosition();
    
    return positionsEqual(head, food_pos);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for boundary collision
    if (checkBoundaryCollision(snake, map)) {
        // In a real implementation, this might trigger game over
        return;
    }
    
    // Check for self collision
    if (checkSelfCollision(snake)) {
        // In a real implementation, this might trigger game over
        return;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
    }
}

bool Rules::positionsEqual(const Position& pos1, const Position& pos2) const {
    return pos1.x == pos2.x && pos1.y == pos2.y;
}