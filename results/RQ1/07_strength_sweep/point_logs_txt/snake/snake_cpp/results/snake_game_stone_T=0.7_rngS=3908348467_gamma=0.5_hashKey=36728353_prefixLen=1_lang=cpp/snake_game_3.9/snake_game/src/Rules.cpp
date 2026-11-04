#include "Rules.h"

Rules::Rules() = default;

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    if (!map.isValidPosition(snake.getPosition())) {
        return true;
    }
    
    // Check if snake collides with itself
    return snake.collidesWithSelf();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    return food.isConsumed(snake);
}

GameState Rules::updateGameState(const Snake& snake, const Food& food, const Map& map) const {
    // Check for collisions first
    if (checkCollision(snake, map)) {
        return GameState::GAME_OVER;
    }
    
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        return GameState::PLAYING;
    }
    
    // If no collisions and no food consumption, game continues
    return GameState::PLAYING;
}