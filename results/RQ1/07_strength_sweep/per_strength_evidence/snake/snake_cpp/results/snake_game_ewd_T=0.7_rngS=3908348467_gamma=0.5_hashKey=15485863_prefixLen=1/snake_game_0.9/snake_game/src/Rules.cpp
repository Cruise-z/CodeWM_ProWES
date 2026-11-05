#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

bool Rules::checkCollision(const Snake& snake, const Map& map) {
    // Check if snake head is out of bounds
    auto head = snake.getHead();
    if (!map.isValidPosition(head.first, head.second)) {
        return true;
    }
    
    // Check if snake collides with itself
    if (snake.collidesWithSelf()) {
        return true;
    }
    
    // No collision detected
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) {
    // Check if snake head is at the same position as food
    auto head = snake.getHead();
    auto foodPos = food.getPosition();
    
    // If food is consumed, it has invalid position (-1, -1)
    if (food.isConsumed()) {
        return false;
    }
    
    // Check if snake head position matches food position
    return (head.first == foodPos.first && head.second == foodPos.second);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // This function could be extended to handle more complex game state updates
    // For now, it's a placeholder that ensures proper state management
    
    // In a more complex game, this might handle scoring, level progression,
    // or other game-specific state changes
}