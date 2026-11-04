#include "Rules.h"

Rules::Rules() {
    // Constructor implementation - no specific initialization needed
}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto headPosition = snake.getPosition();
    
    // Check if the head position is within map boundaries
    return !map.isInBounds(headPosition);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get the snake's head position and food position
    auto snakeHead = snake.getPosition();
    auto foodPosition = food.getPosition();
    
    // Check if snake head is at the same position as food
    return (snakeHead == foodPosition);
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collision with boundaries
    if (checkCollision(snake, map)) {
        return false; // Game over due to collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food at a different position
        food.generate(map.getWidth(), map.getHeight());
    }
    
    // Game continues
    return true;
}