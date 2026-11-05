#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

// Static constant definition
const int Rules::kMaxMoves_ = 1000;

Rules::Rules() {}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Point head_position = snake.getHeadPosition();
    
    // Check if head is out of bounds
    if (!map.isInBounds(head_position)) {
        return true;
    }
    
    // Check if snake collides with itself
    return snake.collidesWithSelf();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // If no food exists, return false
    if (!food.exists()) {
        return false;
    }
    
    // Get the snake's head position
    Point head_position = snake.getHeadPosition();
    
    // Get the food position
    Point food_position = food.getPosition();
    
    // Check if head position matches food position
    return (head_position == food_position);
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // In a real implementation, this could handle scoring, level progression, etc.
    // For now, we just return true to indicate the game should continue
    
    // Check if snake has collided (this is handled by checkCollision)
    // Check if food was consumed (this is handled by checkFoodConsumption)
    
    // For demo purposes, we'll limit the game to kMaxMoves_
    static int move_count = 0;
    move_count++;
    
    if (move_count > kMaxMoves_) {
        return false; // Game over due to max moves reached
    }
    
    return true; // Continue game
}