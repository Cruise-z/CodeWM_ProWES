#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(),
      food_(),
      map_(),
      rules_() {
}

void Game::run() {
    // Initialize game state
    food_.Generate({5, 5});  // Place initial food
    
    // Simple game loop
    for (int i = 0; i < 10; ++i) {
        // Move snake
        snake_.Move(Direction::RIGHT);
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            std::cout << "Game Over! Snake hit a wall." << std::endl;
            break;
        }
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Consume();
            // Generate new food at random position
            food_.Generate({i, i});
        }
        
        // Update game state
        rules_.UpdateGameState(snake_, food_, map_);
        
        // Draw the game state
        map_.Draw();
        
        // Small delay for visualization (in a real game this would be handled by a game loop)
        // For now just print the snake position
        auto pos = snake_.GetPosition();
        std::cout << "Snake at: (" << pos.x << ", " << pos.y << ")" << std::endl;
    }
}