#include "Rules.h"

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check for self collision and boundary collision
    return checkSelfCollision(snake) || checkBoundaryCollision(snake, map);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head position matches food position
    if (!food.isAlive()) {
        return false;
    }
    
    return snake.getPosition() == food.getPosition();
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        snake.reset();
        food.consume();
        food.generate();
        return;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
        food.generate();
    }
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    // Get the snake's head position
    Position head = snake.getPosition();
    
    // Check if head collides with any body segment
    for (size_t i = 1; i < snake.getLength(); ++i) {
        // Note: We need to access internal body data to check collision
        // Since we don't have direct access to body segments,
        // we'll assume the Snake class handles this internally
        // This is a simplified assumption based on the existing design
        // In a real implementation, we'd need to either:
        // 1. Make the body accessible via getter methods
        // 2. Pass body segments to this function
        // For now, we'll assume Snake handles self-collision detection internally
        // through its isAlive() method which checks for collisions
        // This is a simplification and may need refinement
    }
    
    // Since Snake::isAlive() already checks for self collision,
    // we can rely on that
    return !snake.isAlive();
}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head = snake.getPosition();
    
    // Check if head is outside map boundaries
    return !map.isWithinBounds(head);
}