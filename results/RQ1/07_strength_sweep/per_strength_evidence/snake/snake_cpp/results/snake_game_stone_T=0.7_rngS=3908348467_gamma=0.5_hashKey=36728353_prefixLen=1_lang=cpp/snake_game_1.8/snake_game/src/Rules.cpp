#include "Rules.h"

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    return snake.checkCollision(map) || snake.checkSelfCollision();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (food.isConsumed()) {
        return false;
    }
    
    Position snakeHead = snake.getPosition();
    Position foodPos = food.getPosition();
    
    return snakeHead == foodPos;
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false; // Game over
    }
    
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
        return true; // Continue game
    }
    
    return true; // Continue game
}