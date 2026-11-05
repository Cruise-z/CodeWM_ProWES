#include "Rules.h"
#include "Game.h"

Rules::Rules() = default;

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    Position head = snake.getHeadPosition();
    return !map.isValidPosition(head);
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    return snake.collidesWithSelf();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isAvailable()) {
        return false;
    }
    
    Position head = snake.getHeadPosition();
    Position food_pos = food.getPosition();
    
    return head == food_pos;
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map, Game& game) const {
    // Check for boundary collision
    if (checkBoundaryCollision(snake, map)) {
        return false;  // Game over
    }
    
    // Check for self collision
    if (checkSelfCollision(snake)) {
        return false;  // Game over
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map);
    }
    
    // If we reach here, the game continues
    return true;
}