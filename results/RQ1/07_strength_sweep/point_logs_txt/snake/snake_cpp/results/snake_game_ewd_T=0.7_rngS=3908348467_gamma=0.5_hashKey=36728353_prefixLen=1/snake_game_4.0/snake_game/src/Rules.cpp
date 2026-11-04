#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules(const Map& map)
    : map_(map) {
}

bool Rules::checkCollision(const Snake& snake) const {
    // Get the head position
    Position head = snake.getSegments().front();
    
    // Check if head is outside map boundaries
    if (!map_.isValidPosition(head)) {
        return true;
    }
    
    // Check if head collides with any body segment
    return snake.checkSelfCollision();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // If food is not active, it cannot be consumed
    if (!food.isActive()) {
        return false;
    }
    
    // Get the head position of the snake
    Position head = snake.getSegments().front();
    
    // Check if the head position matches the food position
    return head == food.getPosition();
}

void Rules::updateGameState(Snake& snake, Food& food, std::uint32_t& score) const {
    // This function can be extended to handle more complex game state updates
    // For now, it's a placeholder that could be expanded with scoring logic, 
    // level progression, etc.
    
    // If food was consumed, increase score
    if (checkFoodConsumption(snake, food)) {
        score++; // Increment score when food is consumed
    }
}