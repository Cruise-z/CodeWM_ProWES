#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules()
    : game_ticks_(0),
      MAX_GAME_TICKS(10000) {
}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check for self collision
    if (snake.checkSelfCollision()) {
        return true;
    }
    
    // Check for wall collision
    if (snake.checkWallCollision(map)) {
        return true;
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // If no food exists, no consumption can occur
    if (!food.exists()) {
        return false;
    }
    
    // Get the snake's head position
    Position head_position = snake.getHeadPosition();
    
    // Get the food position
    std::optional<Position> food_position = food.getPosition();
    
    // Check if head position matches food position
    return (food_position.has_value() && head_position == food_position.value());
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Increment game ticks
    game_ticks_++;
    
    // Check if game has exceeded maximum ticks (optional game over condition)
    if (game_ticks_ > MAX_GAME_TICKS) {
        // In a real implementation, this might trigger a game over
        // For now, we'll just reset the tick counter
        game_ticks_ = 0;
    }
}