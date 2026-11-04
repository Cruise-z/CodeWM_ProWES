#include "Rules.h"
#include <algorithm>

Rules::Rules()
    : score_per_food_(10) {}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_position = snake.getPosition();
    
    // Check if head is outside the map boundaries
    if (!map.isInside(head_position)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    auto body = snake.getBody();
    // Skip the first element (head) when checking for collisions with body
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head_position) {
            return true;
        }
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head position matches food position
    return snake.getPosition() == food.getPosition();
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
        food.generate(map);
    }
}