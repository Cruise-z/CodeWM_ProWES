#include "Rules.h"

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake has collided with walls or itself
    return checkBoundaryCollision(snake, map) || checkSelfCollision(snake);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head position matches food position
    return snake.getHeadPosition() == food.getPosition();
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // In a real implementation, this could handle more complex state updates
    // For now, it's just a placeholder that could be extended
    (void)snake;
    (void)food;
    (void)map;
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    // Check if snake head collides with any body segment
    return snake.checkSelfCollision();
}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of map bounds
    return !map.isWithinBounds(snake.getHeadPosition());
}