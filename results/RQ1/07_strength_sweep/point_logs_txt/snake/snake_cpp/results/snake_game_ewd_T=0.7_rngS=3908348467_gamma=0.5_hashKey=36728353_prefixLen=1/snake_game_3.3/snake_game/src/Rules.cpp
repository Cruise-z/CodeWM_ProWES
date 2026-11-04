#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::checkCollision(const Snake& snake) const {
    // Check if snake's head collides with boundaries
    Position head = snake.getSegments().front();
    if (!map_.isValidPosition(head)) {
        return true;
    }
    
    // Check if snake collides with itself
    return snake.checkSelfCollision();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isActive()) {
        return false;
    }
    
    Position snake_head = snake.getSegments().front();
    Position food_position = food.getPosition();
    
    return snake_head == food_position;
}

bool Rules::updateGameState(Snake& snake, Food& food, std::uint32_t& score) {
    // Check for collisions
    if (checkCollision(snake)) {
        return false;  // Game over
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow snake
        snake.grow();
        
        // Increase score
        score += 10;
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate();
    }
    
    return true;  // Game continues
}