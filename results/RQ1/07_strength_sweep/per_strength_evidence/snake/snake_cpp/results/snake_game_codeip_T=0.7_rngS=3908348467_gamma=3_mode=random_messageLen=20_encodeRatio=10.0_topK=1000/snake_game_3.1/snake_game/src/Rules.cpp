#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

Rules::Rules() = default;

Rules::~Rules() = default;

bool Rules::check_collision(const Snake& snake, const Map& map) const {
    Position head_position = snake.get_position();
    return !map.is_valid_position(head_position);
}

bool Rules::check_food_consumption(Snake& snake, Food& food) const {
    if (!food.exists()) {
        return false;
    }
    
    Position snake_head = snake.get_position();
    Position food_position = food.get_position();
    
    if (snake_head.x == food_position.x && snake_head.y == food_position.y) {
        snake.grow();
        food.consume();
        return true;
    }
    
    return false;
}

bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (check_collision(snake, map)) {
        return false;  // Game over on collision
    }
    
    // Check for food consumption
    check_food_consumption(snake, food);
    
    // Generate new food if needed
    if (!food.exists()) {
        food.generate();
    }
    
    // Move the snake
    snake.move();
    
    return true;  // Game continues
}