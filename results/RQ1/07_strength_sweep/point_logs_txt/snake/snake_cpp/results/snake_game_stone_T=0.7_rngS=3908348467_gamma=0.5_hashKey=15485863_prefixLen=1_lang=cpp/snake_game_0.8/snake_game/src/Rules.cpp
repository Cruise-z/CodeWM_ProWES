#include "Rules.h"
#include <algorithm>

Rules::Rules()
    : is_running_(true) {}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake head collides with boundaries
    Point head_position = snake.getHeadPosition();
    if (map.isCollision(head_position)) {
        return true;
    }
    
    // Check if snake collides with itself
    if (snake.collidesWithSelf()) {
        return true;
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get snake head position
    Point snake_head = snake.getHeadPosition();
    
    // Get food position
    Point food_position = food.getPosition();
    
    // Check if snake head is at the same position as food
    return (snake_head == food_position);
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        is_running_ = false;
        return false;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
        
        // Generate new food
        std::vector<Point> snake_positions = snake.getPositions();
        food.generate(map.getWidth(), map.getHeight(), snake_positions);
    }
    
    // Move the snake
    snake.move();
    
    return is_running_;
}