#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules() {}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    if (!map.isInBounds(snake.getHeadPosition())) {
        return true;
    }
    
    // Check if snake collides with itself
    if (snake.checkSelfCollision()) {
        return true;
    }
    
    // No collision detected
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is present
    if (!food.isPresent()) {
        return false;
    }
    
    // Check if snake head position matches food position
    return snake.getHeadPosition() == food.getPosition();
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false;  // Game over due to collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Make snake grow
        snake.grow();
        
        // Generate new food
        food.generate(map.getWidth(), map.getHeight());
    }
    
    // Move the snake
    // Note: In a real implementation, the direction would be passed from input
    // For now, we'll assume a default direction (right)
    static const std::pair<int, int> default_direction = {1, 0};
    snake.move(default_direction);
    
    // Game continues
    return true;
}