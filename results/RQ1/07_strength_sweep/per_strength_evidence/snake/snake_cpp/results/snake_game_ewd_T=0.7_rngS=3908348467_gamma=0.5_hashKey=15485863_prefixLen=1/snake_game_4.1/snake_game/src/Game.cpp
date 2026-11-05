#include "Game.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include "Rules.h"
#include <iostream>

Game::Game()
    : snake_(Snake()),
      food_(Food()),
      map_(Map(DEFAULT_WIDTH, DEFAULT_HEIGHT)),
      rules_(Rules()) {
}

void Game::run() {
    // Initialize game components
    food_.generate(map_.getWidth(), map_.getHeight());
    
    // Main game loop
    bool gameRunning = true;
    while (gameRunning) {
        // Clear screen (platform-specific)
        #ifdef _WIN32
            system("cls");
        #else
            system("clear");
        #endif
        
        // Draw the game elements
        map_.draw();
        
        // Update game state
        gameRunning = rules_.updateGameState(snake_, food_, map_);
        
        // Simple delay for demonstration purposes
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 100000000; ++i) {}
    }
}