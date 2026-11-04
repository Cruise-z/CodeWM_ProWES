#include "Rules.h"
#include <algorithm>

const int Rules::DIRECTION_UP = 1;
const int Rules::DIRECTION_RIGHT = 2;
const int Rules::DIRECTION_DOWN = 3;
const int Rules::DIRECTION_LEFT = 4;

Rules::Rules() {}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    auto head_position = snake.getHeadPosition();
    return map.isOutOfBounds(head_position);
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    return snake.checkSelfCollision();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    auto snake_head = snake.getHeadPosition();
    auto food_position = food.getPosition();
    return snake_head == food_position;
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for boundary collision
    if (checkBoundaryCollision(snake, map)) {
        game_over = true;
        return true;
    }
    
    // Check for self collision
    if (checkSelfCollision(snake)) {
        game_over = true;
        return true;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // The game continues, so game_over remains false
        return true;
    }
    
    // No significant changes to game state
    return true;
}