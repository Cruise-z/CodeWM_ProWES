#include "Rules.h"

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake collides with boundaries
    if (checkBoundaryCollision(snake, map)) {
        return true;
    }
    
    // Check if snake collides with itself
    if (checkSelfCollision(snake)) {
        return true;
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if the snake's head position matches the food position
    return snake.getHeadPosition() == food.getPosition();
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        // Game over logic would go here
        return;
    }
    
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.generate(snake, map);
    }
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    return snake.checkSelfCollision();
}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    // Get the head position
    Position head = snake.getHeadPosition();
    
    // Check if head position is within map bounds
    return !map.isWithinBounds(head);
}