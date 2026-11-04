#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake collides with boundaries or itself
    return checkBoundaryCollision(snake, map) || checkSelfCollision(snake);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head position matches food position
    return snake.getHeadPosition() == food.getPosition();
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map);
    }
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    // Get the snake head position
    Point head = snake.getHeadPosition();
    
    // Check if head position matches any body segment (excluding the head itself)
    const auto& body = snake.getBody();
    return std::any_of(body.begin() + 1, body.end(),
                       [&head](const Point& segment) { return segment == head; });
}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    // Get the snake head position
    Point head = snake.getHeadPosition();
    
    // Check if head position is within map bounds
    return !map.isWithinBounds({head.x, head.y});
}