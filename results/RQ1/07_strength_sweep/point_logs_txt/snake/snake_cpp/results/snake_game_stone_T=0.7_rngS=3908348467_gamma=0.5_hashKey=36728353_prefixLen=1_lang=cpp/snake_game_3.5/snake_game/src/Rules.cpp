#include "Rules.h"

Rules::Rules() = default;

/**
 * Checks if the snake collides with the boundaries of the map
 * @param snake The snake to check
 * @param map The game map
 * @return True if collision with boundaries, false otherwise
 */
bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    Position head_position = snake.getPosition();
    return !map.isWithinBounds(head_position);
}

/**
 * Checks if the snake collides with itself
 * @param snake The snake to check
 * @return True if self-collision detected, false otherwise
 */
bool Rules::checkSelfCollision(const Snake& snake) const {
    return snake.checkSelfCollision();
}

/**
 * Checks if the snake has consumed the food
 * @param snake The snake
 * @param food The food
 * @return True if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    Position snake_head = snake.getPosition();
    Position food_position = food.getPosition();
    return snake_head == food_position;
}

/**
 * Updates the game state based on current conditions
 * @param snake The snake
 * @param food The food
 * @param map The game map
 * @return True if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for boundary collision
    if (checkBoundaryCollision(snake, map)) {
        return false;
    }
    
    // Check for self collision
    if (checkSelfCollision(snake)) {
        return false;
    }
    
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food (which generates new food)
        food.consume(map);
    }
    
    // If no collisions and no food consumption, game continues
    return true;
}