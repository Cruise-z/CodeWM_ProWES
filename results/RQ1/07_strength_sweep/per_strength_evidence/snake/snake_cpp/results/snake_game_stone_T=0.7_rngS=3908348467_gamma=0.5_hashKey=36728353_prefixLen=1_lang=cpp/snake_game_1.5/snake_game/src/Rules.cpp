#include "Rules.h"

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head = snake.getPosition();
    
    // Check if head is outside the map boundaries
    if (!map.isWithinBounds(head)) {
        return true;
    }
    
    // Check if head collides with any part of the snake's body
    // (except the head itself)
    std::vector<Position> body = snake.getBody();
    for (size_t i = 1; i < body.size(); ++i) {
        if (head == body[i]) {
            return true;
        }
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get the snake's head position
    Position head = snake.getPosition();
    
    // Get the food position
    Position food_pos = food.getPosition();
    
    // Check if snake head is at the same position as food
    return head == food_pos;
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        // Collision detected, game over
        // In a real game, this might trigger game over logic
        return;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map.getWidth(), map.getHeight());
    }
}