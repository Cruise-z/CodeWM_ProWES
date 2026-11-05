#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::checkCollision(const Snake& snake) const {
    // Check if snake has collided with the map boundaries
    Position head = snake.getSegments().front();
    
    if (!map_.isValidPosition(head)) {
        return true;
    }
    
    // Check if snake has collided with itself
    return snake.checkSelfCollision();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if the snake's head position matches the food position
    if (!food.isActive()) {
        return false;
    }
    
    Position head = snake.getSegments().front();
    Position food_pos = food.getPosition();
    
    return (head == food_pos);
}

void Rules::updateGameState(Snake& snake, Food& food, std::uint32_t& score) const {
    // This function is responsible for updating the game state
    // It could handle scoring, level progression, etc.
    // For now, it's a placeholder that does nothing
    // In a more complex implementation, this might:
    // - Increase score when food is eaten
    // - Check for level completion
    // - Trigger special effects
    (void)snake;  // Unused parameter warning suppression
    (void)food;  // Unused parameter warning suppression
    (void)score; // Unused parameter warning suppression
}