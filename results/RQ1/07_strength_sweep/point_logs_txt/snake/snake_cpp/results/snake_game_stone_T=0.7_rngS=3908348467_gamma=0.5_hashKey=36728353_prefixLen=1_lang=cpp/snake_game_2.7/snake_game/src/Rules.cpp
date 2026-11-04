#include "Rules.h"
#include <algorithm>

// Default constructor
Rules::Rules() = default;

// Check if the snake collides with the boundaries of the map
bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    Point head_position = snake.getPosition();
    return !map.isWithinBounds(head_position);
}

// Check if the snake collides with itself
bool Rules::checkSelfCollision(const Snake& snake) const {
    return snake.collidesWithSelf();
}

// Check if the snake has eaten the food
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isAvailable()) {
        return false;
    }
    
    Point snake_head = snake.getPosition();
    Point food_position = food.getPosition();
    
    return isAtSamePosition(snake_head, food_position);
}

// Update the game state based on current conditions
void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for boundary collision
    if (checkBoundaryCollision(snake, map)) {
        // Handle boundary collision (game over)
        return;
    }
    
    // Check for self collision
    if (checkSelfCollision(snake)) {
        // Handle self collision (game over)
        return;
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
}

// Helper function to check if two points are at the same position
bool Rules::isAtSamePosition(const Point& p1, const Point& p2) const {
    return (p1.x == p2.x && p1.y == p2.y);
}