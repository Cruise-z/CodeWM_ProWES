#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake collides with itself
    if (snake.collidesWithSelf()) {
        return true;
    }
    
    // Check if snake collides with map boundaries
    if (snake.collidesWithBoundary(map)) {
        return true;
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head position matches food position
    return positionsEqual(snake.getPosition(), food.getPosition());
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        // Game over logic would go here
        // For now, we just return
        return;
    }
    
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map);
    }
}

bool Rules::positionsEqual(std::pair<int, int> pos1, std::pair<int, int> pos2) const {
    return (pos1.first == pos2.first && pos1.second == pos2.second);
}