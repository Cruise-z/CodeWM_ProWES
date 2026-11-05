#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::checkCollision(const Snake& snake) const {
    // Check if snake head collides with boundaries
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
    return food.isAtPosition(head);
}

void Rules::updateGameState(Snake& snake, Food& food, std::uint32_t& score, bool& game_over) const {
    // Check for collision - game over if collision occurs
    if (checkCollision(snake)) {
        game_over = true;
        return;
    }
    
    // Check for food consumption - grow snake and generate new food
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
        food.generate();
        score += 10;
    }
}