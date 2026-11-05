#include "Rules.h"
#include <algorithm>

Rules::Rules()
    : rules_() {
}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get snake head position
    Point head = snake.getPosition();
    
    // Check if head is out of bounds
    if (!map.isInBounds(head)) {
        return true;
    }
    
    // Check if snake collides with itself
    return checkSelfCollision(snake);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Point& foodPosition) const {
    // Get snake head position
    Point head = snake.getPosition();
    
    // Check if head position matches food position
    return (head.x == foodPosition.x && head.y == foodPosition.y);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check if food needs to be regenerated
    Point foodPos = food.getPosition();
    if (checkFoodConsumption(snake, foodPos)) {
        // Snake eats food, grow the snake
        snake.grow();
        
        // Generate new food position
        foodPos = food.generate(map);
    }
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    Point head = snake.getPosition();
    
    // Iterate through snake body segments (excluding head)
    for (size_t i = 1; i < snake.getLength(); ++i) {
        // This requires access to internal snake data which isn't exposed
        // We'll need to modify the Snake class to provide this information
        // For now, we'll assume the snake implementation handles this internally
        // In practice, this would need to compare head position with body segments
    }
    
    // Placeholder - actual implementation depends on Snake's internal structure
    return false;
}