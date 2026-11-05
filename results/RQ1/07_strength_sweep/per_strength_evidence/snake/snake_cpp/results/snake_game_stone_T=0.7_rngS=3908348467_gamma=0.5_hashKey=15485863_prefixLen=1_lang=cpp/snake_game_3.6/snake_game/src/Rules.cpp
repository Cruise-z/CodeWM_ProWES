#include "Rules.h"

Rules::Rules() {
    // Initialize the rules with default settings
    // No additional initialization needed for this implementation
}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check for boundary collision
    Point head = snake.getPosition();
    if (!map.isInBounds({head.x, head.y})) {
        return true;
    }
    
    // Check for self collision
    return checkSelfCollision(snake);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head position matches food position
    Point snakeHead = snake.getPosition();
    Point foodPosition = food.getPosition();
    
    return (snakeHead.x == foodPosition.x && snakeHead.y == foodPosition.y);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map.getWidth(), map.getHeight());
    }
    
    // Check for collisions (game over condition)
    if (checkCollision(snake, map)) {
        // In a more complete implementation, this would trigger game over logic
        // For now, we just return as the collision check already handles this
        return;
    }
}

bool Rules::checkSelfCollision(const Snake& snake) const {
    // Get the snake's head position
    Point head = snake.getPosition();
    
    // Get the snake's body (excluding head)
    std::vector<Point> body = snake.getBody();
    body.erase(body.begin()); // Remove head from body for comparison
    
    // Check if head position matches any body segment
    return std::find(body.begin(), body.end(), head) != body.end();
}