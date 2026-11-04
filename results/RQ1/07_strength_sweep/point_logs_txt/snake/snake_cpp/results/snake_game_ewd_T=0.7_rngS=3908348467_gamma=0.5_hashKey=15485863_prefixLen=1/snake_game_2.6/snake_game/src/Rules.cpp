#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules() : game_over_(false) {}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get snake head position
    auto head_pos = snake.getPosition();
    
    // Check collision with map boundaries
    if (!map.isInBounds(head_pos.first, head_pos.second)) {
        return true;
    }
    
    // Check collision with self
    if (snake.collidesWithSelf()) {
        return true;
    }
    
    // No collision detected
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get snake head position and food position
    auto snake_head = snake.getPosition();
    auto food_pos = food.getPosition();
    
    // Check if they are at the same position
    return (snake_head.first == food_pos.first && snake_head.second == food_pos.second);
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        game_over_ = true;
        return false;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food (generates new food position)
        food.consume(map.getWidth(), map.getHeight());
    }
    
    // Game continues
    return true;
}