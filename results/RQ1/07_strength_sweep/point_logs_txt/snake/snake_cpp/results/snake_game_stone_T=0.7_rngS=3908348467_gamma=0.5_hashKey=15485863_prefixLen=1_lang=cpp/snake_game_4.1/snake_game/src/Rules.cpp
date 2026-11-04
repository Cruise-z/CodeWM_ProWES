#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head = snake.getPosition();
    
    // Check if head is out of bounds
    if (!map.isInBounds(head)) {
        return true;
    }
    
    // Check if snake collides with itself
    return checkSelfCollision(snake);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get the snake's head position
    Position head = snake.getPosition();
    
    // Get the food's position
    Position foodPos = food.getPosition();
    
    // Check if head position matches food position
    return head == foodPos;
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // This method could be extended to handle more complex game state updates
    // For now, it's a placeholder for future expansion
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    // Get all snake segments
    const auto& segments = snake.getSegments();
    
    // Get the head position
    Position head = snake.getPosition();
    
    // Check if head collides with any body segment (skip the head itself)
    // We start from index 1 because index 0 is the head
    for (size_t i = 1; i < segments.size(); ++i) {
        if (head == segments[i]) {
            return true;
        }
    }
    
    return false;
}