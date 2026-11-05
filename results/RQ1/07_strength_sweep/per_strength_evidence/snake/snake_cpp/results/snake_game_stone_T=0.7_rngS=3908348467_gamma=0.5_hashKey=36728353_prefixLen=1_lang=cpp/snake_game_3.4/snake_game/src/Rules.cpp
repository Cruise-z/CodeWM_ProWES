#include "Rules.h"

Rules::Rules() {
    // Constructor implementation
}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    Position head_position = snake.getPosition();
    return !map.isWithinBounds(head_position);
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    return snake.checkSelfCollision();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    Position snake_head = snake.getPosition();
    Position food_position = food.getPosition();
    return snake_head == food_position;
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for boundary collision
    if (checkBoundaryCollision(snake, map)) {
        return false; // Game over
    }
    
    // Check for self collision
    if (checkSelfCollision(snake)) {
        return false; // Game over
    }
    
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow snake
        snake.grow();
        
        // Consume food (which will trigger regeneration)
        food.consume(map);
    }
    
    // If we reach here, game continues
    return true;
}