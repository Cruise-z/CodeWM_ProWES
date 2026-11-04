#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the head position
    Position head = snake.GetHead();
    
    // Check if head is out of bounds
    if (!map.IsValidPosition(head)) {
        return true;
    }
    
    // Check if head collides with body (excluding head itself)
    auto head_it = snake.GetBody().begin();
    ++head_it; // Skip the head
    
    return std::find(head_it, snake.GetBody().end(), head) != snake.GetBody().end();
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Position& food_position) const {
    // Get the head position
    Position head = snake.GetHead();
    
    // Check if head position matches food position
    return (head.x == food_position.x && head.y == food_position.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // This method could be used to update score, game state, etc.
    // Currently, it's a placeholder for future enhancements
    (void)snake;  // Unused parameter warning prevention
    (void)food;  // Unused parameter warning prevention
    (void)map;   // Unused parameter warning prevention
}