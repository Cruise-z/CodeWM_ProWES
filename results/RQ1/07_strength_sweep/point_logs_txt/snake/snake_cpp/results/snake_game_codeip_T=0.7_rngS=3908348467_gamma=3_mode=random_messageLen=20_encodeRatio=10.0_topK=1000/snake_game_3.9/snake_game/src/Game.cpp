#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(), food_(), map_(), rules_() {}

void Game::run() {
    // Main game loop
    while (true) {
        // Draw the game state
        map_.draw();
        snake_.draw(); // Assuming Snake has a draw method
        
        // Move the snake
        snake_.move(Direction::RIGHT); // Default movement, would be controlled by input in real implementation
        
        // Check for collisions
        if (rules_.check_collision(snake_.get_position(), map_)) {
            std::cout << "Game Over! Snake hit the wall.\n";
            break;
        }
        
        // Check if snake collided with itself
        if (snake_.has_collided_with_self()) {
            std::cout << "Game Over! Snake collided with itself.\n";
            break;
        }
        
        // Check if snake ate food
        if (rules_.check_food_consumption(snake_.get_position(), food_)) {
            // Grow the snake
            snake_.grow();
            
            // Generate new food
            food_.generate();
        }
        
        // Update game state
        rules_.update_game_state(snake_, food_, map_);
        
        // Simple delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
}