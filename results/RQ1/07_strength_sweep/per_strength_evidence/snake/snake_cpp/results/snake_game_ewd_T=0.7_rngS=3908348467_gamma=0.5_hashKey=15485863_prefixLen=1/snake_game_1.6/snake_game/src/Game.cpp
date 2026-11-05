#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(Point(5, 5))
    , map_(10, 10)
    , rules_() {
    // Initialize food at a random position
    food_.Generate(map_.GetWidth(), map_.GetHeight());
}

void Game::run() {
    // Main game loop
    while (true) {
        // Draw the game state
        map_.Draw();
        snake_.Move(Direction::RIGHT);  // Move snake right for demonstration
        
        // Check for food consumption
        if (rules_.CheckFoodConsumption(snake_, food_)) {
            snake_.Grow();
            food_.Generate(map_.GetWidth(), map_.GetHeight());
        }
        
        // Check for collisions
        if (rules_.CheckCollision(snake_, map_)) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Update game state
        GameState state = rules_.UpdateGameState(snake_, food_, map_);
        if (state == GameState::GAME_OVER) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Small delay to control game speed (for demonstration purposes)
        // In a real implementation, this would be replaced with proper timing
        // For now, we'll just break after one iteration for simplicity
        break;
    }
}