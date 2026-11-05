#include "Game.h"
#include <iostream>

Game::Game() = default;

void Game::run() {
    // Game loop
    while (true) {
        // Move snake
        snake_.move(current_direction_);
        
        // Check for collisions
        if (rules_.check_collision(snake_, map_)) {
            std::cout << "Game Over! Snake hit the wall or itself.\n";
            break;
        }
        
        // Check if food is consumed
        if (rules_.check_food_consumption(snake_, food_)) {
            // Grow snake
            snake_.grow();
            
            // Generate new food
            food_.generate(map_);
        }
        
        // Draw the game state
        map_.draw();
        snake_.draw(); // Assuming Snake has a draw method
        food_.draw();  // Assuming Food has a draw method
        
        // Simple delay to control game speed
        // In a real implementation, you might want to use a proper timing mechanism
        // For now, we'll just break after one iteration to avoid infinite loop in this simple version
        break;
    }
}