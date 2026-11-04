#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check for self collision first
    if (checkSelfCollision(snake)) {
        return true;
    }
    
    // Check for boundary collision
    if (checkBoundaryCollision(snake, map)) {
        return true;
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get snake head position
    Position head = snake.getHeadPosition();
    
    // Check if head position matches food position
    return head == food.getPosition();
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // In a real implementation, this would handle input and more complex game logic
    // For now, we'll just move the snake and check for collisions/consumption
    
    // Move the snake (in a real game, this would be controlled by input)
    snake.move(Direction::RIGHT);
    
    // Check for collisions
    if (checkCollision(snake, map)) {
        return;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
        food.generate(map.getWidth(), map.getHeight());
    }
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    // Get head position
    Position head = snake.getHeadPosition();
    
    // Check if head collides with any body segment except the head itself
    // We skip the first element (head) since we're comparing head with body segments
    auto head_it = snake.body_.begin();
    ++head_it; // Skip head
    
    return std::any_of(head_it, snake.body_.end(), 
        [&head](const Position& segment) { return segment == head; });
}

bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    // Get head position
    Position head = snake.getHeadPosition();
    
    // Check if head is outside map boundaries
    return !map.isInBounds(head);
}