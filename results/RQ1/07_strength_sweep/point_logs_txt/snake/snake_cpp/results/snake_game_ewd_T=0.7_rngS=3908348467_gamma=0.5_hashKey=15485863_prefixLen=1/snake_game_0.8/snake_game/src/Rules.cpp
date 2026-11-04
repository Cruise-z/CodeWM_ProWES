#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

bool Rules::checkCollision(const Snake& snake, const Map& map) {
    // Get the head position of the snake
    auto head = snake.getHead();
    
    // Check if head is outside the map boundaries
    if (!map.isValidPosition(head.first, head.second)) {
        return true;
    }
    
    // Check if snake collides with itself
    if (snake.collidesWithSelf()) {
        return true;
    }
    
    // No collision detected
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) {
    // Get the head position of the snake
    auto head = snake.getHead();
    
    // Get the position of the food
    auto foodPos = food.getPosition();
    
    // Check if snake head is at the same position as food
    return (head.first == foodPos.first && head.second == foodPos.second);
}

void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // This function is currently a placeholder
    // In a more complex game, this could handle scoring, level progression,
    // or other game state updates
    
    // For now, we simply ensure the snake and food remain in valid states
    // The actual game logic is handled in Game::run() where:
    // - Snake growth is handled when food is consumed
    // - Food regeneration happens when food is consumed
    // - Collision detection prevents continuation when game ends
    
    // This function could be expanded to:
    // - Update score
    // - Handle level changes
    // - Manage game speed increases
    // - Implement power-ups or special items
}