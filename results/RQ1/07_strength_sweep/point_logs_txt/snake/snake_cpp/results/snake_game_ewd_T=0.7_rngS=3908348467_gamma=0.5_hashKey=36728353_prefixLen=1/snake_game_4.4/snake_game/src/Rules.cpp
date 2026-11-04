#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::checkCollision(const Snake& snake) const {
    // Check if snake has collided with itself
    if (snake.checkSelfCollision()) {
        return true;
    }

    // Check if snake has collided with map boundaries
    const auto& segments = snake.getSegments();
    if (segments.empty()) {
        return false;
    }

    Position head = segments[0];
    return !map_.isValidPosition(head);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isActive()) {
        return false;
    }

    const auto& segments = snake.getSegments();
    if (segments.empty()) {
        return false;
    }

    Position head = segments[0];
    Position food_pos = food.getPosition();
    return head == food_pos;
}

void Rules::updateGameState(Snake& snake, Food& food, std::uint32_t& score) const {
    // This function can be extended to handle more complex game state updates
    // For now, it's a placeholder that could be expanded with scoring logic, etc.
    (void)snake;  // Unused parameter warning suppression
    (void)food;   // Unused parameter warning suppression
    (void)score;  // Unused parameter warning suppression
}