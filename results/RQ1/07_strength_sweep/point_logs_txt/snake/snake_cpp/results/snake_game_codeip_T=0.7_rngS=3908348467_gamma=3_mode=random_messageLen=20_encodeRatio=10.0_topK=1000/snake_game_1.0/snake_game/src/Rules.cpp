#include "Rules.h"

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check for self collision and boundary collision
    return checkSelfCollision(snake) || checkBoundaryCollision(snake, map);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head position matches food position
    return snake.getPosition() == food.getPosition() && food.isActive();
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        // Game over logic would go here
        return;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
    }
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    // Get snake head position
    auto head = snake.getPosition();
    
    // Iterate through snake body segments (excluding head)
    for (size_t i = 1; i < snake.getLength(); ++i) {
        // Compare head position with each body segment
        if (head == snake.getBodySegment(i)) {
            return true;
        }
    }
    
    return false;
}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    // Get snake head position
    auto head = snake.getPosition();
    
    // Check if head position is within map boundaries
    return !map.isValidPosition(head);
}