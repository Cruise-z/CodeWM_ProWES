#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules() = default;

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    auto head_position = snake.getPosition();
    return !map.isValidPosition(head_position);
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    return snake.collidesWithSelf();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isActive()) {
        return false;
    }
    
    auto snake_head = snake.getPosition();
    auto food_position = food.getPosition();
    
    return positionsEqual(snake_head, food_position);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for boundary collision
    if (checkBoundaryCollision(snake, map)) {
        // Game over logic would typically be handled elsewhere
        return;
    }
    
    // Check for self collision
    if (checkSelfCollision(snake)) {
        // Game over logic would typically be handled elsewhere
        return;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
        food.generate(map);
    }
}

bool Rules::positionsEqual(std::pair<int, int> pos1, std::pair<int, int> pos2) const {
    return (pos1.first == pos2.first && pos1.second == pos2.second);
}