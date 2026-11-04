#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::checkCollision(const Snake& snake) const {
    // Check if snake head hits the wall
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
        return false; // Game over
    }
    
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Increase score
        score++;
        
        // Consume the food
        food.consume();
    }
    
    return true; // Game continues
}