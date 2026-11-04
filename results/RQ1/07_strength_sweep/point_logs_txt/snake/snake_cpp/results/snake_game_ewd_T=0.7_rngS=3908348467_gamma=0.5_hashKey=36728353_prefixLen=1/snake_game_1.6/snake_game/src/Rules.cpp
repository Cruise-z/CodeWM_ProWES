#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules() {}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    if (!map.isInBounds(snake.getPosition())) {
        return true;
    }
    
    // Check for self collision
    return checkSelfCollision(snake);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head position matches food position
    return (snake.getPosition() == food.getPosition()) && food.isAvailable();
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
        food.generate(map.getWidth(), map.getHeight());
    }
    
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false; // Game over
    }
    
    return true; // Game continues
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    // Get snake head position
    auto head = snake.getPosition();
    
    // Check if head position matches any body segment (excluding the head itself)
    const auto& body = snake.getBody(); // Assuming Snake has a method to get body segments
    
    // Since body_ stores segments with head at index 0, we start checking from index 1
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head) {
            return true; // Self collision detected
        }
    }
    
    return false;
}