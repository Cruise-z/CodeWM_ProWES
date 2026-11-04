#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check for self collision
    if (checkSelfCollision(snake)) {
        return true;
    }
    
    // Check for boundary collision
    if (checkBoundaryCollision(snake, map)) {
        return true;
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head is at food position
    return isSnakeAtFood(snake, food);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
    }
    
    // Check for collisions
    if (checkCollision(snake, map)) {
        // Handle game over logic here if needed
        return;
    }
}

bool Rules::isSnakeAtFood(const Snake& snake, const Food& food) const {
    if (!food.isActive()) {
        return false;
    }
    
    Point snake_head = snake.getHeadPosition();
    Point food_position = food.getPosition();
    
    return snake_head == food_position;
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    Point head = snake.getHeadPosition();
    const auto& segments = snake.getSegments();
    
    // Start from the second segment since the head is always at position 0
    for (std::size_t i = 1; i < segments.size(); ++i) {
        if (head == segments[i]) {
            return true;
        }
    }
    
    return false;
}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    return !map.isInBounds(snake);
}