#include "Rules.h"
#include <algorithm>

Rules::Rules() {
    // Constructor implementation
}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake has collided with walls
    Point head = snake.getHead();
    if (!map.isWithinBounds(head.x, head.y)) {
        return true;
    }
    
    // Check if snake has collided with itself
    return snake.checkSelfCollision();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake's head is at the food position
    Point head = snake.getHead();
    return food.isAtPosition(head.x, head.y);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // This method can be used to update game state variables
    // For now, it's a placeholder that does nothing
    // In a more complex implementation, this might update scores, levels, etc.
}

bool Rules::isGameOver(const Snake& snake, const Map& map) const {
    return checkCollision(snake, map);
}

bool Rules::isGameWon(const Snake& snake) const {
    // In a basic implementation, there's no win condition
    // This can be extended to check for reaching a certain length or score
    return false;
}