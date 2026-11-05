#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules() : game_over_(false) {
    // Constructor initializes game over flag to false
}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    // Get the head position of the snake
    auto head_position = snake.getHeadPosition();
    
    // Check if head position is within map boundaries
    return !map.isInBounds(head_position);
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    // Delegate to snake's own collision check
    return snake.collidesWithSelf();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // If no food is present, return false
    if (!food.isPresent()) {
        return false;
    }
    
    // Get snake head position and food position
    auto snake_head = snake.getHeadPosition();
    auto food_position = food.getPosition();
    
    // Check if they match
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
        
        // Generate new food
        food.generate();
    }
    
    // If we reach here, game state was updated successfully
    return true;
}