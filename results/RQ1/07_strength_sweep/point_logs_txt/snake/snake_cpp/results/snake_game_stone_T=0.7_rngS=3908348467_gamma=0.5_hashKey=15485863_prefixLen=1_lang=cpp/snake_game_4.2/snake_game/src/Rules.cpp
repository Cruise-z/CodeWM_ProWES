#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the head position of the snake
    Position head = snake.getPosition();
    
    // Check if the head is outside the map boundaries
    return !map.isInBounds(head);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get the head position of the snake
    Position snakeHead = snake.getPosition();
    
    // Check if the snake head is at the same position as the food
    return food.isAtPosition(snakeHead);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // This method currently does nothing, but can be extended to handle
    // more complex game state updates in the future
    // For example, checking for self-collision, scoring, etc.
}