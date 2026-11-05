#include "Rules.h"

// Constructor implementation
Rules::Rules() {
    // Initialize rules engine with default settings
}

// Check if the snake has collided with itself or the map boundaries
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get snake head position
    auto head = snake.getPosition();
    
    // Check if head position is outside map boundaries
    if (!map.isValidPosition(head)) {
        return true;
    }
    
    // Check for self-collision (head collides with any body segment)
    auto body = snake.getBody();
    for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
        if (head == body[i]) {
            return true;
        }
    }
    
    return false;
}

// Check if the snake has consumed the food
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get snake head position
    auto head = snake.getPosition();
    
    // Check if snake head position matches food position
    return food.consume(head);
}

// Update the game state based on current conditions
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false;  // Game over due to collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.generate(map.getWidth(), map.getHeight());
    }
    
    // If no collision and no game over condition, continue game
    return true;
}