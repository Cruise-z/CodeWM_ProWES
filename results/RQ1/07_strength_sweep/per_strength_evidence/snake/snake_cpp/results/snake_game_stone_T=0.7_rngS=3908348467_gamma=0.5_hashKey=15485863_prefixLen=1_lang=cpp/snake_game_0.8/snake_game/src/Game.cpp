#include "Game.h"
#include <iostream>

Game::Game()
    : snake_(), food_(), map_(), rules_() {}

void Game::run() {
    // Main game loop
    while (rules_.updateGameState(snake_, food_, map_)) {
        // In a real implementation, this would handle input, update, render cycle
        // For now, we'll just show the map
        map_.draw();
        
        // Simple delay to slow down the game for demonstration
        // In a real implementation, this would be replaced with proper game timing
        for (volatile int i = 0; i < 1000000; ++i);
    }
    
    std::cout << "Game Over!" << std::endl;
}