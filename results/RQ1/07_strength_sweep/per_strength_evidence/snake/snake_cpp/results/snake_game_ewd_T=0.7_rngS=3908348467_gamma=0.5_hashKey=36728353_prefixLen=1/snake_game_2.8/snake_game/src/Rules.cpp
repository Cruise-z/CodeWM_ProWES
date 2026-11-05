#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules(const Map& map)
    : map_(map) {}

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
    
    Position head = segments.front();
    return !map_.isValidPosition(head);
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    const auto& segments = snake.getSegments();
    if (segments.empty()) {
        return false;
    }
    
    Position head = segments.front();
    return food.isAtPosition(head);
}

void Rules::updateGameState(Snake& snake, Food& food, std::uint32_t& score, bool& game_over) const {
    // Check for collisions
    if (checkCollision(snake)) {
        game_over = true;
        return;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
        food.generate();
        score += 10;
    }
}