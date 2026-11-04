#include "Rules.h"

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of map bounds
    Position head = snake.getHeadPosition();
    if (!map.isValidPosition(head)) {
        return true;
    }
    
    // Check if snake collides with itself
    return snake.checkSelfCollision();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    Position head = snake.getHeadPosition();
    return food.isAtPosition(head);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        // Game over logic would go here
        return;
    }
    
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
        food.generate();
    }
}