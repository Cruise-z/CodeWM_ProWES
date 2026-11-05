#include "Rules.h"

Rules::Rules() = default;

bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    Position head = snake.GetPosition();
    return !map.IsWithinBounds(head);
}

bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    if (food.IsConsumed()) {
        return false;
    }
    
    Position snake_head = snake.GetPosition();
    Position food_position = food.GetPosition();
    
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

void Rules::UpdateGameState(Snake& snake, Food& food, Map& map) {
    // This method could be extended to handle more complex game state updates
    // For now, it's a placeholder that ensures the components are used
    (void)snake;
    (void)food;
    (void)map;
}