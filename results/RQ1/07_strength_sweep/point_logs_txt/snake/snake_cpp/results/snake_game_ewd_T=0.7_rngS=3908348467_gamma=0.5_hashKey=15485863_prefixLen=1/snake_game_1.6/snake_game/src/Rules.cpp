#include "Rules.h"

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the head position of the snake
    const Point& head = snake.GetHeadPosition();
    
    // Check if head is outside the map boundaries
    if (!map.IsWithinBounds(head)) {
        return true;
    }
    
    // Check if snake collides with itself
    // We start from index 1 because index 0 is the head
    for (std::size_t i = 1; i < snake.GetLength(); ++i) {
        if (PointsEqual(head, snake.GetHeadPosition())) {
            return true;
        }
    }
    
    return false;
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is available
    if (!food.IsAvailable()) {
        return false;
    }
    
    // Get the head position of the snake and food position
    const Point& snake_head = snake.GetHeadPosition();
    const Point& food_pos = food.GetPosition();
    
    // Check if snake head position matches food position
    return PointsEqual(snake_head, food_pos);
}

GameState Rules::UpdateGameState(const Snake& snake, const Food& food, const Map& map) const {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        return GameState::GAME_OVER;
    }
    
    // Check if food was consumed
    if (CheckFoodConsumption(snake, food)) {
        return GameState::RUNNING;
    }
    
    // If no collision and no food consumption, game continues
    return GameState::RUNNING;
}

bool Rules::PointsEqual(const Point& p1, const Point& p2) const {
    return (p1.x == p2.x && p1.y == p2.y);
}