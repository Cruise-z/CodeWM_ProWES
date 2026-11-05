#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::checkCollision(const Snake& snake) const {
    // Check if snake has collided with the map boundaries
    Position head = snake.getSegments().front();
    if (!map_.isValidPosition(head)) {
        return true;
    }
    
    // Check if snake has collided with itself
    return snake.checkSelfCollision();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is active
    if (!food.isActive()) {
        return false;
    }
    
    // Get the snake's head position
    Position head = snake.getSegments().front();
    
    // Check if the head position matches the food position
    return head == food.getPosition();
}

void Rules::updateGameState(Snake& snake, Food& food, std::uint32_t& score) const {
    // This function is responsible for updating the game state
    // based on current conditions. For example, it could:
    // 1. Increase score when food is consumed
    // 2. Handle game over conditions
    // 3. Update any other game statistics
    
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Increase score
        score++;
        
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
    }
    
    // Check for collisions and handle game over
    if (checkCollision(snake)) {
        // In a real game, this might trigger a game over state
        // For now, we just return
        return;
    }
}