#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules(const Map& map)
    : map_(map) {}

bool Rules::checkCollision(const Snake& snake) const {
    // Check if snake head collides with map boundaries
    Position head = snake.getSegments().front();
    if (!map_.isValidPosition(head)) {
        return true;
    }
    
    // Check if snake head collides with itself
    return snake.checkSelfCollision();
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head is at the same position as food
    Position head = snake.getSegments().front();
    Position food_pos = food.getPosition();
    
    return head == food_pos;
}

void Rules::updateGameState(Snake& snake, Food& food, bool& game_over) const {
    // Check for collisions
    if (checkCollision(snake)) {
        game_over = true;
        return;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.generate(snake.getSegments());
    }
}